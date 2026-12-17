# AI 使用紀錄

| 日期 | 操作者 | AI 工具 | 任務 | 產出 | 人工確認／驗收 |
|---|---|---|---|---|---|
| 2026-12-11 | 提問者（組員姓名待填） | ChatGPT | 依原始精簡版 SDD 與團隊約定，改用股票模擬交易主題，建立規格、3 個 US、9 條 AC、類別設計及 AI 使用紀錄；不實作 Java | spec.md、類別圖、README.md、AI_USAGE.md | 待全組審查；未實作、未執行 AcceptanceCheck、未 commit |

## 本次提示詞

> 我選擇股票模擬交易管理系統，請依照原始 spec_精簡版.md 及團隊約定，建立完整專題規格書、三個使用者故事、九條 AC、類別設計及 AI_USAGE.md，暫時不要實作 Java 程式。

## 人工確認事項

- 組員姓名、分工及第 1–10 週實際授課語法。
- 初始資金、模擬費率、價格、移動加權平均成本及整數元四捨五入規則。
- 每條 AC 的前提、操作、預期數值與訊息格式。
- 全組確認後再開始 US-1；不得一次要求 AI 實作多個故事。
- 本紀錄只涵蓋本次新專題規格建立，沒有宣稱任何 Java 測試已通過。

## 2026-12-15 US-2 獨立實作

操作者：組員乙（姓名待本人填寫）；工具：ChatGPT。

提示詞：根據之前的股票模擬交易管理系統 spec.md 及五項團隊約定，開始獨立實作 US-2 賣出金融商品，使用預先建立的模擬持倉進行 AC-2.1～AC-2.3 測試，提供完整 Java 專案 ZIP、詳細中文註解、實際編譯驗收結果及 AI_USAGE.md。不要實作 US-1 和 US-3，並提供整合至組員 GitHub 專案的方法。

產出：10 個 Java 檔案、README.md、TEST_RESULTS.txt。原 spec 保留不變；獨立測試以預設持倉替代原規格要求的 buy() 前置操作，整合時必須恢復使用實際 buy()。共用類別為暫時版本，待團隊確認。

驗收：JDK 21 編譯（--release 8），AC-2.1～2.3 全部 PASS；額外規則檢查 PASS。尚未整合 US-1、US-3，尚未 commit 或 push。本人逐行理解及授課語法確認待完成。

## 2026-12-17｜US-1 買入及 US-2 回歸驗收

- 工具：ChatGPT；操作者：提問者（姓名與分工待團隊確認）。
- 提示詞：選擇版本 A（沿用原 US-2，依團隊約定分階段完成主控台完整專題）。
- 本階段只實作 US-1；保留 US-2 原 sell() 邏輯，不實作 US-3。
- 依據：spec.md 第 0、2、3（US-1）、4、5 節。
- 修改：TradingSystem.java（buy）、Holding.java（addPurchase）、InvestorAccount.java（applyPurchase）、AcceptanceCheck.java（新增 AC-1.1～1.3；US-2 前提改成真實 buy）、Main.java、README.md、TEST_RESULTS.txt、AI_USAGE.md。
- 實際驗收：Java 21 的 jdk.compiler 編譯成功，AC-1.1～1.3、AC-2.1～2.3 全部 PASS，6/6；額外規則檢查 PASS。已執行 Main。
- 沿用原模擬價格、費率、輸入契約及精確訊息格式。未增加 GUI、網路、資料庫、程式檔案讀寫或鍵盤選單。
- 尚未確認其他組員的最新 GitHub 程式；本版基於先前獨立 US-2 ZIP，沒有改動遠端專案，未 commit 或 push。須取得組員同意、逐行理解及重跑驗收後才可提交。

## 2026-12-17｜US-3 投資組合查詢及最終回歸驗收

- 工具：ChatGPT；操作者：提問者（姓名與分工待團隊確認）。
- 提示詞：「繼續實作 US-3 投資組合查詢功能，保留已完成的 US-1 與 US-2，實際執行全部九條 AC，更新 AI_USAGE.md，並提供最終完整 Java 專題 ZIP。」
- 依據：spec.md 第 0、2（R7、R9）、3（US-3）、4、5 節。
- 範圍：僅實作 US-3；保留 buy()、sell() 的原程式及六條既有測試。
- 修改：TradingSystem.java（市值、損益、printHoldings 方法過載）；AcceptanceCheck.java（新增 ac31、ac32、ac33 與額外查詢測試）；Main.java（完整交易流程展示）；更新 spec.md 的實作狀態、README.md、TEST_RESULTS.txt、本紀錄。
- 設計：以既有陣列順序顯示非零持倉，使用固定模擬價，查詢不改動帳戶。printHoldings 兩個多載印出並回傳相同字串供驗收，未添加其他使用者功能；仍不使用 GUI、資料庫、網路、檔案讀寫、真實行情及鍵盤選單。
- 實際驗收：Java 21 內含的 javac 編譯器編譯成功，AC-1.1～AC-3.3 皆 PASS，9/9。額外規則檢查 PASS（含查無商品、賣光持倉、已實現與負未實現損益合計）。Main 成功執行。
- 限制：基於前一版獨立 ZIP，非組員最新 GitHub 程式；未 commit、push 或 PR，課程語法範圍、個別組員理解與正式審查待確認。
