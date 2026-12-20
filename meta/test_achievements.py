"""Git 成就的自動偵測（跟 python-playground 同一份規則）與回報內容。"""
import json
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(ROOT))
sys.path.insert(0, str(ROOT / "scripts"))

import report  # noqa: E402

ENV = {"GITHUB_REPOSITORY": "o/java-playground", "GITHUB_RUN_ID": "9", "PR_NUMBER": "1", "PR_HEAD_SHA": "abcdef1", "PR_AUTHOR": "stu"}


def test_detect_achievements_lenient():
    from judge.achievements import detect
    merged = [{"merged_at": "2026-12-01T00:00:00Z", "base": {"repo": {"full_name": "Stu/java-playground"}}},
              {"merged_at": None, "base": {"repo": {"full_name": "stu/java-playground"}}}]
    got = detect(head_ref="feat/q-a", commit_messages=["feat: a", 'Revert "feat: a"\n\nThis reverts commit abc.'], fork_full_name="stu/java-playground", fork_merged_prs=merged)
    assert got == ["q00", "q04", "q06"]
    assert detect(head_ref="main", commit_messages=["x"], fork_full_name="s/p", fork_merged_prs=[]) == []
    # merge 的是對老師 repo 開的 PR（base 不是 fork 自己）不算
    assert detect(head_ref="f", commit_messages=["x"], fork_full_name="s/p", fork_merged_prs=[{"merged_at": "t", "base": {"repo": {"full_name": "o/p"}}}]) == ["q00"]


def test_detect_script_survives_api_failures():
    import detect_achievements as d
    env = {"GITHUB_REPOSITORY": "o/p", "PR_NUMBER": "3", "PR_HEAD_REPO": "stu/p", "PR_HEAD_REF": "feat/x"}

    def boom(*a, **k):
        raise RuntimeError("x")
    assert d.run(env, get=boom) == []
    assert d.run({**env, "PR_HEAD_REPO": "bad repo; rm"}, get=boom) == []

    def fake(path, paginate=False):
        return [{"commit": {"message": "feat"}}] if "commits" in path else []
    assert d.run(env, get=fake) == ["q00"]


def test_report_includes_achievements():
    body = json.loads(report.build_body({"problems": [{"id": "p-a"}]}, ENV, ["q00"]))
    assert body["achievements"] == ["q00"]
    assert "achievements" not in json.loads(report.build_body({"problems": [{"id": "p-a"}]}, ENV))
