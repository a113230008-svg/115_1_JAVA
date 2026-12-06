# 第八週AI使用與驗證紀錄

學生姓名／學號：楊子奇/A113230008。一次主要活動填一列即可；沒有真實AI也能用課堂模擬完成。不要上傳帳密、個資或未授權內容。

| 使用目的與來源 | Prompt／建議摘要 | 採納或拒絕及理由 | 人工驗證方式與結果 | 最終修改 |
|---|---|---|---|---|
| 課堂模擬完成 | 無 | 無 | 執行 CompareMissions（{1, 3, 4}，exit 0）。一般車指令 4 為 無效指令、樣本 2、95.0%；重型車探索得 3 樣本、指令 4 鑽探扣 8 能源至 11、樣本 6（55.00000000000001%），與預期相符。證據如下:<img width="1791" height="668" alt="image" src="https://github.com/user-attachments/assets/dd52ffa7-6297-4167-b64d-179eb6d45975" />| 跟著老師完成 TODO 1～4 |

## 虛構填寫示範（非學生本人紀錄，非真實AI對話）

| 使用目的與來源 | Prompt／建議摘要 | 採納或拒絕及理由 | 人工驗證方式與結果 | 最終修改 |
|---|---|---|---|---|
| 課堂Code Review，教師設計的模擬AI | 讓重型車探索得3份；建議在子類別新增同名private explore | 拒絕此做法；父類別private方法不被覆寫，execute仍走父類別流程 | 先預測可編譯但不改產量；HeavyRoverTry的「探索後」與「完成後狀態維持」顯示「不符」；加@Override編譯失敗；修正後同入口十五行都顯示「相符」 | 移除無效private方法，改覆寫protected int exploreYield()，保留drill與execute |

本人E1預測：腳本 {1, 3, 4} 下，一般車探索得 2 樣本、指令 4 回 無效指令、最終樣本 2、95.0%；重型車探索得 3 樣本、指令 4 鑽探扣 8 能源加 3 樣本、最終樣本 6、電量約 55.0%。
修正前commit／證據：修正前 Build Output。證據:<img width="1846" height="197" alt="image" src="https://github.com/user-attachments/assets/d62d46f3-bb9a-4766-aa01-e50d381c89d3" />
修正後commit／相同案例重測：重測 CompareMissions（{1, 3, 4}）輸出與上述一致（一般車能源 14→19→19、樣本 2、任務未完成；重型車能源 14→19→11、樣本 6、任務成功）。
三至五句補強Prompt：無；本週為課堂跟著老師實作完成，未另行使用 AI 提問。

若另用真實AI，新增一列，記工具及日期，分開說明哪些建議採納、哪些由本人修改。AI宣稱通過不算人工驗證。
<img width="1791" height="668" alt="image" src="https://github.com/user-attachments/assets/dd52ffa7-6297-4167-b64d-179eb6d45975" />
