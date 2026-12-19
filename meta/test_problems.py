"""出題者的結構檢查：每題檔案齊全、起始檔沒被動過、起始檔編譯得過且過不了公開測試（空白拿不到分）。"""
import hashlib
import json
from pathlib import Path

import pytest

from judge.core import problem_dirs, read_problem, run_tests

ROOT = Path(__file__).resolve().parents[1]
DIRS = problem_dirs(ROOT)
assert all(p.parent.name in ("basic", "oop") for p in DIRS)


def test_there_are_problems():
    assert DIRS


@pytest.mark.parametrize("pdir", DIRS, ids=lambda p: p.name)
def test_files_and_metadata(pdir):
    meta = read_problem(pdir)
    assert meta["id"] == pdir.name and meta["title"] and meta["chapter"]
    for f in ["README.md", "Solution.java", "tests/PublicTests.java"]:
        assert (pdir / f).is_file(), f
    chapters = {c["id"]: c for c in json.loads((ROOT / "problems" / "chapters.json").read_text(encoding="utf-8"))}
    assert meta["chapter"] in chapters
    if chapters[meta["chapter"]].get("track") == "programming-java":      # 程式設計題：public class Solution＋main，測試用 Solution.main 餵輸入
        assert "public class Solution" in (pdir / "Solution.java").read_text(encoding="utf-8")
        return
    assert "public " not in (pdir / "Solution.java").read_text(encoding="utf-8").split("class", 1)[0].replace("public static", ""), "起始檔不能有 public 類別"


@pytest.mark.parametrize("pdir", DIRS, ids=lambda p: p.name)
def test_starter_is_untouched_and_red(pdir):
    meta = read_problem(pdir)
    assert hashlib.sha256((pdir / "Solution.java").read_bytes()).hexdigest() == meta["starter_sha256"], "Solution.java 和 starter_sha256 不一致（改了起始檔要重新 build）"
    r = run_tests(pdir / "Solution.java", [("public", pdir / "tests" / "PublicTests.java")])
    assert r.compiled, r.compile_error
    assert r.cases and not all(c.passed for c in r.cases), "起始檔通過了所有公開測試（空白就拿分）"
