"""python -m judge.grade — 官方評分（在 upstream 的 workflow 裡跑，用 upstream 自己的 judge 與測資）。

    python -m judge.grade --upstream . --student ../pr --hidden ../hidden --changed changed.txt --out result.json

信任模型與輸出格式與 python-playground 相同（Course-Site 的回報端點共用）：
- 只有 `problems/<basic|oop>/<id>/Solution.java` 會被拿來評分，其餘路徑一律只記錄、不採用；評分用 upstream 的題目與測試。
- 螢幕輸出（公開的 Actions 紀錄）絕不印隱藏測資的內容，只印題號、通過數與沒過的隱藏測試編號。
"""
from __future__ import annotations

import argparse
import hashlib
import json
import re
import shutil
import sys
import tempfile
from pathlib import Path

from .core import problem_dirs, read_problem, run_tests

MAX_SOLUTION_BYTES = 100 * 1024
MAX_REVEAL_CASES = 3
ALLOWED = re.compile(r"^problems/(?:basic|oop)/(p-[a-z0-9]+(?:-[a-z0-9]+)*)/Solution\.java$")


def classify(changed: list[str], known: dict[str, str]) -> tuple[list[str], list[str]]:
    ids, rejected = [], []
    for raw in changed:
        path = raw.strip().replace("\\", "/")
        if not path:
            continue
        m = ALLOWED.match(path)
        if m and known.get(m.group(1)) == path.split("/")[1]:
            if m.group(1) not in ids:
                ids.append(m.group(1))
        else:
            rejected.append(path)
    return ids, rejected


def read_student_solution(student_root: Path, folder: str, pid: str) -> tuple[Path | None, str]:
    root = student_root.resolve()
    f = root / "problems" / folder / pid / "Solution.java"
    if f.is_symlink():
        return None, "Solution.java 不能是捷徑（symlink）"
    if not f.is_file():
        return None, "找不到 Solution.java（可能被刪除）"
    try:
        f.resolve().relative_to(root)
    except ValueError:
        return None, "Solution.java 的位置不合法"
    if f.stat().st_size > MAX_SOLUTION_BYTES:
        return None, "Solution.java 太大（上限 100 KB）"
    return f, ""


def _empty(pid, title, status, note=""):
    return {"id": pid, "title": title, "status": status, "note": note, "public": {"passed": 0, "total": 0},
            "hidden": {"passed": 0, "total": 0}, "rules": {"passed": 0, "total": 0}, "fails": [], "reveal": []}


def grade_problem(upstream: Path, folder: str, pid: str, student_solution: Path, hidden_file: Path | None) -> dict:
    pdir = upstream / "problems" / folder / pid
    meta = read_problem(pdir)
    tests = [("public", pdir / "tests" / "PublicTests.java")]
    if hidden_file and hidden_file.is_file():
        tests.append(("hidden", hidden_file))
    r = run_tests(student_solution, tests)
    if not r.compiled:
        row = _empty(pid, meta["title"], "fail", "編譯失敗：" + r.compile_error[:200])
        row["fails"] = [{"scope": "public", "name": "編譯", "reason": "compile"}]
        return row
    pub = [c for c in r.cases if c.scope == "public"]
    hid = [c for c in r.cases if c.scope == "hidden"]
    fails = [{"scope": "public", "name": c.name, "reason": c.reason} for c in pub if not c.passed]
    fails += [{"scope": "hidden", "name": f"hidden-{i + 1}", "reason": c.reason} for i, c in enumerate(hid) if not c.passed]
    reveal = []
    for i, c in enumerate(hid):
        if c.passed or len(reveal) >= MAX_REVEAL_CASES:
            continue
        reveal.append({"index": i + 1, "reason": c.reason, "stdin": "", "expected": c.expected, "actual": c.actual, "error": c.error})
    return {"id": pid, "title": meta["title"], "status": "pass" if not fails else "fail",
            "public": {"passed": sum(c.passed for c in pub), "total": len(pub)},
            "hidden": {"passed": sum(c.passed for c in hid), "total": len(hid)},
            "rules": {"passed": 0, "total": 0}, "fails": fails, "reveal": reveal}


JUDGE_FILES = ("core.py", "grade.py", "Check.java", "Runner.java")


def solution_key(solution: Path, hidden_file: Path | None, tests_dir: Path | None = None) -> str:
    """這份答案「在目前的測試下」的指紋：答案本身＋隱藏測試＋公開測試＋評分程式。都沒變，評分結果就一定一樣，可以不重跑；
    老師改了測試或評分程式，指紋就變，下次提交會自動重評。"""
    h = hashlib.sha256()
    h.update(solution.read_bytes())
    h.update(b"\0")
    h.update(hidden_file.read_bytes() if hidden_file and hidden_file.is_file() else b"")
    h.update(b"\0")
    for name in JUDGE_FILES:
        f = Path(__file__).with_name(name)
        h.update(f.read_bytes() if f.is_file() else b"")
        h.update(b"\0")
    if tests_dir and tests_dir.is_dir():
        for f in sorted(p for p in tests_dir.rglob("*") if p.is_file() and "__pycache__" not in p.parts):
            h.update(f.relative_to(tests_dir).as_posix().encode() + b"\0" + f.read_bytes() + b"\0")
    return h.hexdigest()


def run(upstream: Path, student: Path, hidden_dir: Path, changed: list[str], known: dict | None = None) -> dict:
    folders = {read_problem(p)["id"]: p.parent.name for p in problem_dirs(upstream)}      # 題目 id → 所在資料夾（basic｜oop）
    ids, rejected = classify(changed, folders)
    problems, skipped = [], []
    for pid in ids:
        sol, why = read_student_solution(student, folders[pid], pid)
        if sol is None:
            problems.append(_empty(pid, pid, "invalid", why))
            continue
        hidden_file = hidden_dir / pid / "HiddenTests.java"
        key = solution_key(sol, hidden_file, upstream / "problems" / folders[pid] / pid / "tests")
        if known and known.get(pid) == key:               # 跟上次評分時完全一樣（答案、隱藏測試、公開測試、評分程式都沒變）→ 不重評、不回報
            skipped.append(pid)
            continue
        row = grade_problem(upstream, folders[pid], pid, sol, hidden_file)
        row["solution_key"] = key
        problems.append(row)
    return {"schema": 1, "problems": problems, "rejected_paths": rejected[:20], "skipped": skipped}


def log_summary(result: dict) -> None:
    for p in result["problems"]:
        pub, hid = p["public"], p["hidden"]
        bad = [f["name"] for f in p["fails"] if f["scope"] == "hidden"]
        extra = f"；沒過的隱藏測試：{', '.join(bad)}" if bad else ""
        note = f"　{p['note']}" if p.get("note") else ""
        print(f"{p['id']}: {p['status']}　公開 {pub['passed']}/{pub['total']}　隱藏 {hid['passed']}/{hid['total']}{extra}{note}")
    if result["rejected_paths"]:
        print(f"（另有 {len(result['rejected_paths'])} 個檔案不在評分範圍內，已忽略）")
    if result.get("skipped"):
        print(f"（{len(result['skipped'])} 題跟上次評分時完全一樣，沒有重新評分：{', '.join(result['skipped'][:30])}）")
    if not result["problems"] and not result.get("skipped"):
        print("這個 PR 沒有改到任何題目的 Solution.java，沒有可評分的內容。")


def main(argv=None) -> int:
    ap = argparse.ArgumentParser(prog="judge.grade")
    ap.add_argument("--upstream", required=True, type=Path)
    ap.add_argument("--student", required=True, type=Path)
    ap.add_argument("--hidden", required=True, type=Path)
    ap.add_argument("--changed", required=True, type=Path)
    ap.add_argument("--out", required=True, type=Path)
    ap.add_argument("--known", type=Path, default=None, help="題號→上次評分指紋的 JSON；沒有、壞掉＝全部都評")
    a = ap.parse_args(argv)
    known = None
    if a.known and a.known.is_file():
        try:
            k = json.loads(a.known.read_text(encoding="utf-8"))
            known = {str(i): v for i, v in k.items() if isinstance(v, str)} if isinstance(k, dict) else None
        except (ValueError, OSError):
            known = None
    result = run(a.upstream, a.student, a.hidden, a.changed.read_text(encoding="utf-8").splitlines(), known)
    a.out.write_text(json.dumps(result, ensure_ascii=False), encoding="utf-8")
    log_summary(result)
    return 0


if __name__ == "__main__":
    sys.exit(main())
