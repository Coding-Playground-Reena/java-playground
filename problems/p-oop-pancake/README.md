# 鐵皮屋鬆餅

鬆餅店採客製化點餐：先選鬆餅種類，再選 1 到 3 種配料。請設計抽象類別 `Pancake` 與兩個子類別 `SweetPancake`、`SavoryPancake`。

## 配料價格

| 甜味 | 價格 | | 鹹味 | 價格 |
|---|---|---|---|---|
| Matcha | 20 | | SmokedChicken | 30 |
| Caramel | 16 | | Bacon | 25 |
| Blueberry | 18 | | Tuna | 22 |
| Chocolate | 12 | | Ham | 20 |
| Honey | 12 | | Corn | 12 |

## 基底

- `SweetPancake`：原味鬆餅，基底 20 元，名稱結尾是 `Pancake`
- `SavoryPancake`：生菜鬆餅，基底 30 元，名稱結尾是 `Vegetable Pancake`

## 折扣（活動期間）

把配料依價格**由高到低**排序（價格相同就依名稱字母順序）：

- 甜味：最高價原價；第二高價 5 折；第三高價（最低價）再 5 折（也就是原價的 25%）
- 鹹味：最高價原價；第二高價折 10 元；第三高價再折 10 元（也就是總共折 20 元）。折完價格最低是 0。
- 折扣後的價格是整數（甜味的折扣用整數除法：`價格 / 2`、`價格 / 4`）。

範例：Sweet + Matcha + Chocolate + Honey → `20 + 20 + 12/2 + 12/4 = 49`。

## Pancake

- `Pancake(String... toppings)`（子類別也用 `SweetPancake(String... toppings)` 這樣的建構元）
- `abstract int price()`：回傳含基底與折扣的價格
- `String name()`：配料名稱**依字母遞增排序**，用空白連接，再接上基底名稱。例：`Chocolate Honey Matcha Pancake`、`Corn Ham Tuna Vegetable Pancake`

## Receipt

`static String receipt(java.util.List<Pancake> items)` 回傳（用 `\n` 連接，最後沒有多餘換行）：

```
---Tin House Pancake Receipt---
Chocolate Pancake: 32
Corn Ham Tuna Vegetable Pancake: 45
Total : 77
```

每份一行 `<名稱>: <價格>`（依傳入順序），最後一行 `Total : <總額>`（注意冒號前有空白）。

> 只要編輯 `Solution.java`，**不要**在類別前面加 `public`。起始檔已經放好空殼讓它能編譯，你要把 TODO 補完。
