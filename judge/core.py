"""judge.core — 編譯並執行 Java 題目的測試（公開測資與隱藏測資共用同一份）。

流程：把『學生的 Solution.java』＋ judge/Check.java ＋ judge/Runner.java ＋ 測試檔複製進一個暫存資料夾，
javac 編譯（UTF-8）→ 用乾淨的環境執行 `java Runner`，結果由 Runner 寫成 JSONL 檔（不靠 stdout，學生的程式也會印東西）。
注意：學生的程式碼與測試跑在同一個 JVM 裡，所以這個評分是『寬鬆偵測』，不是防作弊——作弊的痕跡會留在學生的 PR 裡。
"""
from __future__ import annotations

import json
import os
import shutil
import subprocess
import tempfile
from dataclasses import dataclass, field
from pathlib import Path

HERE = Path(__file__).resolve().parent
COMPILE_TIMEOUT = 60
RUN_TIMEOUT = 60
CLEAN_ENV = {"PATH": os.environ.get("PATH", ""), "LANG": "C.UTF-8", "JAVA_TOOL_OPTIONS": "-Dfile.encoding=UTF-8"}


@dataclass
class CaseResult:
    scope: str
    name: str
    passed: bool
    reason: str = ""         # wrong | error | timeout | compile
    expected: str = ""
    actual: str = ""
    error: str = ""


@dataclass
class RunResult:
    compiled: bool
    compile_error: str = ""
    cases: list[CaseResult] = field(default_factory=list)


TRACK_DIRS = ("basic", "oop")


def read_problem(pdir: Path) -> dict:
    return json.loads((pdir / "problem.json").read_text(encoding="utf-8"))


def problem_dirs(root: Path) -> list[Path]:
    """problems/basic/（Java 程式設計）與 problems/oop/（Java 物件導向）底下的所有題目資料夾。"""
    return sorted((p for t in TRACK_DIRS if (Path(root) / "problems" / t).is_dir()
                   for p in (Path(root) / "problems" / t).iterdir() if (p / "problem.json").is_file()), key=lambda p: p.name)


def run_tests(solution: Path, tests: list[tuple[str, Path]]) -> RunResult:
    """tests＝[(scope, 測試檔路徑)]，測試檔的 public class 名稱必須等於檔名（PublicTests／HiddenTests）。"""
    with tempfile.TemporaryDirectory() as tmp:
        src, out = Path(tmp) / "src", Path(tmp) / "out"
        src.mkdir()
        out.mkdir()
        shutil.copy(HERE / "Check.java", src / "Check.java")
        shutil.copy(HERE / "Runner.java", src / "Runner.java")
        shutil.copy(solution, src / "Solution.java")
        for _, t in tests:
            shutil.copy(t, src / t.name)
        files = sorted(str(p) for p in src.glob("*.java"))
        try:
            c = subprocess.run(["javac", "-encoding", "UTF-8", "-proc:none", "-nowarn", "-d", str(out), *files],
                               capture_output=True, text=True, timeout=COMPILE_TIMEOUT, env=CLEAN_ENV, cwd=tmp)
        except subprocess.TimeoutExpired:
            return RunResult(False, "編譯逾時")
        if c.returncode != 0:
            first = next((l for l in c.stderr.splitlines() if "error:" in l), c.stderr.strip()[:200])
            return RunResult(False, first.replace(str(src) + "/", "").strip())
        result_file = Path(tmp) / "result.jsonl"
        args = [f"{scope}:{t.stem}" for scope, t in tests]
        try:
            subprocess.run(["java", "-Xmx256m", "-Xss512k", "-cp", str(out), "Runner", str(result_file), *args],
                           capture_output=True, text=True, timeout=RUN_TIMEOUT, env=CLEAN_ENV, cwd=tmp, stdin=subprocess.DEVNULL)
        except subprocess.TimeoutExpired:
            pass
        cases: list[CaseResult] = []
        if result_file.is_file():
            for line in result_file.read_text(encoding="utf-8").splitlines():
                if not line.strip():
                    continue
                d = json.loads(line)
                cases.append(CaseResult(d["scope"], d["name"], bool(d["pass"]), d.get("reason", ""), d.get("expected", ""), d.get("actual", ""), d.get("error", "")))
        return RunResult(True, "", cases)
