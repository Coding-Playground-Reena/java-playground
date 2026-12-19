"""python -m judge.grade — 官方評分（在 upstream 的 workflow 裡跑，用 upstream 自己的 judge 與測資）。

    python -m judge.grade --upstream . --student ../pr --hidden ../hidden --changed changed.txt --out result.json

信任模型與輸出格式與 python-playground 相同（Course-Site 的回報端點共用）：
- 只有 `problems/<basic|oop>/<id>/Solution.java` 會被拿來評分，其餘路徑一律只記錄、不採用；評分用 upstream 的題目與測試。
- 螢幕輸出（公開的 Actions 紀錄）絕不印隱藏測資的內容，只印題號、通過數與沒過的隱藏測試編號。
"""
from __future__ import annotations

import argparse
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


def run(upstream: Path, student: Path, hidden_dir: Path, changed: list[str]) -> dict:
    known = {read_problem(p)["id"]: p.parent.name for p in problem_dirs(upstream)}      # 題目 id → 所在資料夾（basic｜oop）
    ids, rejected = classify(changed, known)
    problems = []
    for pid in ids:
        sol, why = read_student_solution(student, known[pid], pid)
        if sol is None:
            problems.append(_empty(pid, pid, "invalid", why))
            continue
        problems.append(grade_problem(upstream, known[pid], pid, sol, hidden_dir / pid / "HiddenTests.java"))
    return {"schema": 1, "problems": problems, "rejected_paths": rejected[:20]}


def log_summary(result: dict) -> None:
    for p in result["problems"]:
        pub, hid = p["public"], p["hidden"]
        bad = [f["name"] for f in p["fails"] if f["scope"] == "hidden"]
        extra = f"；沒過的隱藏測試：{', '.join(bad)}" if bad else ""
        note = f"　{p['note']}" if p.get("note") else ""
        print(f"{p['id']}: {p['status']}　公開 {pub['passed']}/{pub['total']}　隱藏 {hid['passed']}/{hid['total']}{extra}{note}")
    if result["rejected_paths"]:
        print(f"（另有 {len(result['rejected_paths'])} 個檔案不在評分範圍內，已忽略）")
    if not result["problems"]:
        print("這個 PR 沒有改到任何題目的 Solution.java，沒有可評分的內容。")


def main(argv=None) -> int:
    ap = argparse.ArgumentParser(prog="judge.grade")
    ap.add_argument("--upstream", required=True, type=Path)
    ap.add_argument("--student", required=True, type=Path)
    ap.add_argument("--hidden", required=True, type=Path)
    ap.add_argument("--changed", required=True, type=Path)
    ap.add_argument("--out", required=True, type=Path)
    a = ap.parse_args(argv)
    result = run(a.upstream, a.student, a.hidden, a.changed.read_text(encoding="utf-8").splitlines())
    a.out.write_text(json.dumps(result, ensure_ascii=False), encoding="utf-8")
    log_summary(result)
    return 0


if __name__ == "__main__":
    sys.exit(main())
