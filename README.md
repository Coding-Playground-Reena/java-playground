# Java Playground

在自己的 fork 裡練習 Java：**Java 程式設計**（變數、判斷、迴圈、字串、陣列、集合、方法、例外、檔案…）與 **Java 物件導向**（類別、封裝、繼承、多型…）。每題寫完推上去，老師的系統會自動評分，結果同步到你的學習 Portal。

## 怎麼開始

1. 在 Portal「設定」申請 Playground 並填上你的 GitHub 帳號，等老師核准（核准前評分結果不會記錄，PR 上會出現一則說明留言）。
2. 按右上角 **Fork**，把 fork 複製到你的電腦：`git clone <你的 fork 網址>`
3. 到 fork 的 **Actions** 分頁，按一次 *I understand my workflows, go ahead and enable them*。
4. 開新的 branch：`git switch -c feat/q-<題目名>`，例如 `feat/q-book-info`。

## 做一題

每一題是 `problems/basic/<題目>/`（Java 程式設計）或 `problems/oop/<題目>/`（Java 物件導向）資料夾：

| 檔案 | 說明 |
|---|---|
| `README.md` | 題目說明、類別與方法的規格 |
| `Solution.java` | **你要編輯的檔案**。起始檔已經放好空殼讓它能編譯，把 `TODO` 補完。**程式設計題**（`basic/`，`p-jasg-*`、`p-jpr-*`）要寫 `public class Solution` 加 `main`，用鍵盤輸入測；**物件導向題**（`oop/`，`p-oop-*`）所有類別都寫在這個檔案裡，**不要**在類別前面加 `public` |
| `tests/PublicTests.java` | 公開測試，可以直接看、直接跑 |

### 在本機跑公開測試

需要 JDK 17 以上與 Python 3：

```bash
python -m judge.status <題目id>      # 只跑這一題；不給參數就跑你改過的所有題目
```

（這個指令也會在你每次 push 之後，在你 fork 的 Actions 裡自動跑。）

### 送出評分

1. `git add` → `git commit` → `git push -u origin <你的 branch>`
2. 到老師的 repo 開一個 Pull Request（base 是 `main`，從你的 fork 開）。
3. 幾分鐘內 PR 會出現評分結果：公開測試＋隱藏測試。**這個 PR 不會被合併，合併按鈕被鎖住是正常的。**
4. Portal 的「練習」分頁會自動更新（15 秒檢查一次，也可以按「🔄 重新整理」）。

隱藏測試不會公布內容；沒過的話，你可以在 Portal 選擇查看（最多 3 個沒過的案例）。

## 每題的寫法提醒

- 所有類別都寫在同一個 `Solution.java` 裡；物件導向題的類別不要加 `public`，程式設計題只有 `Solution` 本身是 `public`。
- 不要改類別、方法的名稱與參數——測試是用這些名稱呼叫的。
- 輸出的格式（標點、空白、換行）要和題目說明一樣。

### 輸出怎麼比對

每題 README 的提示框會寫明這題用哪一種：

| 類型 | 規則 |
|---|---|
| 有輸入的題目（最常見） | 輸入前想印什麼提示、有沒有印都可以；評分只看輸出的**最後幾行**，結果那幾行的文字、標點、空格、大小寫要和範例一致 |
| 選單／多輪互動的題目 | 提示可以不印，或**照範例的提示文字原樣印**；改寫成別的文字會被當成輸出而不通過。空行不影響 |
| 格式本身是考點的題目 | **逐字完全一致**，連提示、標點、空格、換行都會比對 |

> 數字要和前面的文字隔開：預期 `42`，輸出 `答案：42` 可以，`答案42` 不行。

## Git 成就

做題目的同時順便練 git，Portal 的「練習」分頁有一面**成就牆**（Python 與 Java 共用同一面牆，在哪個 repo 拿到都算）。這裡的評分 PR 會**自動偵測**下面三個，不用另外提交：

| 成就 | 怎麼拿到 |
|---|---|
| 第一次 push | 在自己的 branch（不是 `main`）commit，並對老師的 repo 開評分 PR |
| 自己 fork 裡的 PR 流程 | 在你自己的 fork 走 `feat → dev → main`，每一步都開 PR 並 merge（不是對老師的 repo 開的那個） |
| Revert | 用 `git revert <雜湊>` 撤銷一個 commit（保留預設的 `This reverts commit …` 訊息），再推上去評分 |

「解決衝突」和選修挑戰（Cherry-pick、Squash）的關卡在 [python-playground 的 quests](https://github.com/Coding-Playground-Reena/python-playground/tree/main/quests)，用那個 repo 做；做完一樣會點亮同一面成就牆。

