"""python -m judge.status — 學生在本機／fork 的 CI 裡跑公開測試（只跑你改過的題目；沒改過的視為未作答）。"""
from __future__ import annotations

import hashlib
import subprocess
import sys
from pathlib import Path

from .core import problem_dirs, read_problem, run_tests


def attempted(pdir: Path, meta: dict) -> bool:
    return hashlib.sha256((pdir / "Solution.java").read_bytes()).hexdigest() != meta.get("starter_sha256")


def main() -> int:
    root = Path(".")
    only = [Path(a.rstrip("/")).name for a in sys.argv[1:] if not a.startswith("-")]     # 可以給題目 id，也可以給 problems/<id> 路徑
    bad = 0
    for pdir in problem_dirs(root):
        meta = read_problem(pdir)
        if only and meta["id"] not in only:
            continue
        if not only and not attempted(pdir, meta):
            continue
        r = run_tests(pdir / "Solution.java", [("public", pdir / "tests" / "PublicTests.java")])
        if not r.compiled:
            print(f"✗ {meta['id']}：編譯失敗　{r.compile_error}")
            bad += 1
            continue
        ok = sum(c.passed for c in r.cases)
        print(f"{'✓' if ok == len(r.cases) else '✗'} {meta['id']}　{meta['title']}　公開測試 {ok}/{len(r.cases)}")
        for c in r.cases:
            if not c.passed:
                detail = f"預期 {c.expected!r}，實際 {c.actual!r}" if c.reason == "wrong" else (c.error or c.reason)
                print(f"    ✗ {c.name}：{detail}")
        bad += ok != len(r.cases)
    return 1 if bad else 0


if __name__ == "__main__":
    sys.exit(main())
