# 股票模擬交易管理系統｜最終主控台版

Java / Console / SDD。US-1 買入、US-2 賣出、US-3 投資組合查詢全部實作，九條 AC 已實際通過。採固定模擬價格與自訂費率，不是真實下單系統。

## 執行方式（Windows PowerShell）
解壓縮，進入 StockTrading_Final 資料夾。需安裝 JDK（本版以 Java 21 編譯和測試）。
```powershell
chcp 65001
javac -encoding UTF-8 -d out (Get-ChildItem src -Filter *.java).FullName
java -cp out AcceptanceCheck
java -cp out Main
```
Linux/macOS：編譯可使用 `javac -encoding UTF-8 -d out src/*.java`。
若 Java 21 終端中文字亂碼，可加上 `"-Dstdout.encoding=UTF-8"` 參數。

Main 依原規格直接傳入交易參數，自動示範買入、賣出、查詢，不提供鍵盤輸入選單。

## 功能與驗收
- US-1：商品與資金檢查、手續費、合併持有成本。
- US-2：商品與持倉檢查、交易費稅、成本分攤、已實現損益。
- US-3：查詢全部／指定商品；空持倉處理；市值、總資產與損益。
- AcceptanceCheck：九條 AC 全部 PASS；額外規則檢查 PASS。查詢測試會先印出內容供核對，再輸出驗收結果。詳見 TEST_RESULTS.txt。
- spec.md：原規格、五項團隊約定、完整 AC、UML 設計。只更新實作狀態與查詢方法回傳型別說明，不變更需求。
- AI_USAGE.md：三次分階段開發的紀錄。
- diagrams/class_diagram.svg：UML 圖。

## 程式架構
src/ 共 10 個 Java 檔：FeePolicy、FinancialAsset、Stock、ETF、Bond、Holding、InvestorAccount、TradingSystem、Main、AcceptanceCheck。TradingSystem 的 buy() 與 sell() 保留原版邏輯，printHoldings() 與 printHoldings(String code) 以方法過載實現查詢，印出並回傳相同字串供驗收。所有金額以整數元 long 計算。

## GitHub 整合及交付
本版源於先前 US-1／US-2 ZIP，不是其他組員 GitHub 的最新副本。先與全組確認正式規格、分工、程式版本及語法範圍；不要直接覆蓋組員的既有檔案。建立獨立分支，逐檔比對及整合，保留他們的測試與 AI 使用紀錄，執行全部 AcceptanceCheck，確認通過後再 commit/push 並建立 PR。
本版尚未 commit、push、PR，亦未取得全組正式審查確認。
