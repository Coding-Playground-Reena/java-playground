"""評分只重跑有變動的題目：答案指紋、known.json、回報分批（跟 python-playground 同一套規則）。"""
import json
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(ROOT))
sys.path.insert(0, str(ROOT / "scripts"))

from judge import grade  # noqa: E402
import fetch_known  # noqa: E402
import report  # noqa: E402

ENV = {"GITHUB_REPOSITORY": "o/java-playground", "GITHUB_RUN_ID": "9", "PR_NUMBER": "1", "PR_HEAD_SHA": "abcdef1", "PR_AUTHOR": "stu"}


def _first_problem():
    d = sorted(p for p in (ROOT / "problems" / "basic").iterdir() if (p / "Solution.java").is_file())[0]
    return d.name, d


def _student(tmp_path, pid, src):
    dst = tmp_path / "student" / "problems" / "basic" / pid / "Solution.java"
    dst.parent.mkdir(parents=True, exist_ok=True)
    dst.write_text(src.read_text(encoding="utf-8"), encoding="utf-8")
    return tmp_path / "student", f"problems/basic/{pid}/Solution.java"


def test_unchanged_solution_is_skipped_and_changed_one_is_regraded(tmp_path):
    pid, d = _first_problem()
    student, changed = _student(tmp_path, pid, d / "Solution.java")
    r1 = grade.run(ROOT, student, tmp_path / "hidden", [changed])
    key = r1["problems"][0]["solution_key"]
    assert len(key) == 64 and r1["skipped"] == []
    r2 = grade.run(ROOT, student, tmp_path / "hidden", [changed], {pid: key})
    assert r2["problems"] == [] and r2["skipped"] == [pid]
    (student / changed).write_text((d / "Solution.java").read_text(encoding="utf-8") + "\n// 改過\n", encoding="utf-8")
    r3 = grade.run(ROOT, student, tmp_path / "hidden", [changed], {pid: key})
    assert [p["id"] for p in r3["problems"]] == [pid] and r3["problems"][0]["solution_key"] != key


def test_known_file_missing_or_broken_means_grade_everything(tmp_path):
    pid, d = _first_problem()
    student, changed = _student(tmp_path, pid, d / "Solution.java")
    changed_txt, out, bad = tmp_path / "changed.txt", tmp_path / "out.json", tmp_path / "known.json"
    changed_txt.write_text(changed + "\n", encoding="utf-8")
    bad.write_text("{not json", encoding="utf-8")
    for known in (None, bad):
        args = ["--upstream", str(ROOT), "--student", str(student), "--hidden", str(tmp_path / "h"), "--changed", str(changed_txt), "--out", str(out)]
        if known:
            args += ["--known", str(known)]
        assert grade.main(args) == 0
        assert len(json.loads(out.read_text(encoding="utf-8"))["problems"]) == 1


def test_fetch_known_returns_empty_on_any_failure_and_filters_junk():
    env = {"REPORT_URL": "https://x", "REPORT_SECRET": "s" * 40, "GITHUB_REPOSITORY": "o/p", "PR_AUTHOR": "stu"}
    assert fetch_known.fetch(env, post=lambda *a, **k: (200, json.dumps({"ok": True, "keys": {"p-a": "k1", "p-b": 5}}))) == {"p-a": "k1"}
    assert fetch_known.fetch(env, post=lambda *a, **k: (500, "")) == {}
    assert fetch_known.fetch({**env, "REPORT_URL": ""}, post=lambda *a, **k: (200, "{}")) == {}


def test_report_is_sent_in_batches_of_100(tmp_path, monkeypatch):
    sent = []
    monkeypatch.setattr(report, "post_full", lambda url, secret, body, **k: (sent.append(json.loads(body)) or (200, '{"ok":true,"accepted":%d}' % len(sent[-1]["problems"]))))
    (tmp_path / "result.json").write_text(json.dumps({"problems": [{"id": f"p-a{i}"} for i in range(250)]}), encoding="utf-8")
    for k, v in {**ENV, "REPORT_URL": "https://x", "REPORT_SECRET": "s" * 40, "ACHIEVEMENTS_FILE": str(tmp_path / "none.json"), "GITHUB_OUTPUT": str(tmp_path / "o.txt")}.items():
        monkeypatch.setenv(k, v)
    assert report.main([str(tmp_path / "result.json")]) == 0
    assert [len(b["problems"]) for b in sent] == [100, 100, 50]
