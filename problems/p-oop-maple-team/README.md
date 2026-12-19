# 組隊拳擊機排行

遊戲裡有五種職業，每個職業有固定的基礎攻擊力：

| 職業 | 類別 | 基礎攻擊力 |
|---|---|---|
| 劍士 | `Warrior` | 40 |
| 弓箭手 | `Bowman` | 25 |
| 法師 | `Magician` | 30 |
| 盜賊 | `Thief` | 50 |
| 海盜 | `Pirate` | 34 |

## Hero（抽象父類別）

- `abstract int attack()`：單一角色回傳基礎攻擊力；隊伍回傳隊伍的 BUFF
- `abstract String teammate()`：單一角色回傳暱稱；隊伍回傳所有成員的暱稱

## 五個職業類別

`Warrior(String nickname)`、`Bowman(String nickname)`、`Magician(String nickname)`、`Thief(String nickname)`、`Pirate(String nickname)`，都繼承 `Hero`。
另外每個職業類別要有 `int rank()`（職業順序：Warrior 0、Bowman 1、Magician 2、Thief 3、Pirate 4），排序用。
（提示：`rank()` 也可以放在 `Hero` 裡面，讓 `Team` 不需要用 `instanceof`。）

## Team（隊伍，也是一種 Hero）

- `Team()`、`void add(Hero member)`
- `attack()` ＝ **BUFF**：
  - 所有成員基礎攻擊力的總和
  - 如果同一個職業有 k 位成員（k ≥ 2），額外增加 `(k − 1) ×` 該職業基礎攻擊力
  - 例：3 位劍士 → 總和 120，再加 2 × 40 = 80，BUFF 是 200
- `teammate()`：所有成員的暱稱，**先依職業順序、同職業再依暱稱字母順序**排序，用 `, ` 連接

## Ranking

`static String rank(java.util.List<Hero> heroes)`：依 `attack()` **由高到低**排序（相同的先加入的在前面），每個一行 `<teammate()> BUFF=<attack()>`，行與行用 `\n` 連接。
排行榜必須用迴圈走過清單，對每個元素呼叫 `teammate()` 與 `attack()`（多型）。

> 只要編輯 `Solution.java`，**不要**在類別前面加 `public`。起始檔已經放好空殼讓它能編譯，你要把 TODO 補完。
