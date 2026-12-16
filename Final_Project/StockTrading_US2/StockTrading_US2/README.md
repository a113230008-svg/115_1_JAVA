# 股票模擬交易管理系統 US-2 獨立開發版

僅實作賣出，無 buy() 或 printHoldings()。原 spec.md 未修改。獨立測試使用模擬持倉而非實際買入，屬測試前提的暫時替代，非完整團隊驗收。共用類別及方法名稱待全組確認。

## Windows PowerShell

在本資料夾執行：

```powershell
chcp 65001
javac -encoding UTF-8 -d out src/*.java
java '-Dfile.encoding=UTF-8' -cp out AcceptanceCheck
java '-Dfile.encoding=UTF-8' -cp out Main
```

## 整合到組員 GitHub

```powershell
git clone https://github.com/a113230008-svg/115_1_JAVA.git
cd 115_1_JAVA
git switch -c feature/us2-sell
```

若 Final_Project 已有共用 Java 類別，勿覆蓋：比對 TradingSystem.sell、Holding.deductSale、InvestorAccount.applySale、計費方法與 getter，將必要邏輯合併到現有類別。AcceptanceCheck 保留其他組員測試，新增 ac21～ac23，改用實際 buy 建立持倉。AI_USAGE.md 追加紀錄，不覆蓋其他組員內容。若團隊尚無共用類別，可將本獨立版放在 Final_Project/us2-standalone/（先與組員確認），勿與正式 src 一起編譯。原始規格不得被獨立版覆蓋。

整合後在實際 src 所在目錄重新編譯、執行 AcceptanceCheck；所有已實作故事均須 PASS。獨立版只有 3/3，不代表整合通過。回到 repo 根目錄，以 git status、git diff 核對，只 stage 自己修改的檔案，不提交 out 或 class。若採上述獨立資料夾且團隊同意：

```powershell
git add Final_Project/us2-standalone
git diff --cached
git commit -m "feat: implement standalone US-2 sell"
git push -u origin feature/us2-sell
```

在 GitHub 建立 Pull Request，base main、compare feature/us2-sell，告知組員尚待整合。若正式整合則改用實際修改檔案的路徑，不要提交獨立資料夾。需具有協作者權限。
