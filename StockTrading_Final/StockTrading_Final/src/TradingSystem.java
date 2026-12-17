// 完整交易系統：US-1 買入、US-2 賣出、US-3 投資組合查詢。
public class TradingSystem {
    private FinancialAsset[] assets;
    private Holding[] holdings;
    private InvestorAccount account;
    // 預設帳戶符合 R1：100 萬現金、零持倉。
    public TradingSystem() {
        this(1000000L, new int[] {0, 0, 0}, new long[] {0, 0, 0});
    }
    // 僅供獨立測試建立前提；三個陣列位置依序對應 2330、0050、B001。
    // 測試資料須符合規格的持倉及資金前提，不是買入功能。
    TradingSystem(long cash, int[] quantities, long[] costs) {
        assets = new FinancialAsset[] {
            new Stock("2330", "台積電", 1100),
            new ETF("0050", "台灣50", 100),
            new Bond("B001", "模擬公債", 1000)
        };
        holdings = new Holding[assets.length];
        for (int i = 0; i < assets.length; i++) {
            holdings[i] = new Holding(assets[i], quantities[i], costs[i]);
        }
        account = new InvestorAccount(cash, 0);
    }
    // 找不到商品時回傳 -1；使用 equals 比較字串內容。
    private int findIndex(String code) {
        for (int i = 0; i < assets.length; i++) {
            if (assets[i].getCode().equals(code)) return i;
        }
        return -1;
    }
    // US-1：使用既有的商品、持倉與帳戶，不另外建立第二個帳戶。
    public String buy(String code, int price, int quantity) {
        // R6：先檢查商品是否存在，再檢查資金。
        int i = findIndex(code);
        if (i == -1) return "拒絕：查無商品 " + code;

        // R2、R3、R8：以 long 計算成交額；多型取得不同商品手續費。
        // 買入不收交易稅，手續費已由 FinancialAsset 四捨五入。
        long amount = (long) price * quantity;
        long fee = assets[i].calculateFee(amount);
        long expense = amount + fee;

        // 資金等於支出時允許買入；拒絕時不改動任何資料。
        if (account.getCash() < expense) return "拒絕：資金不足";

        // R4：同一商品的數量及成本直接累加，包含買入手續費。
        holdings[i].addPurchase(quantity, expense);
        account.applyPurchase(expense);

        // 回傳規格第 4 節要求的完整訊息。
        return "成功：買入 " + code + " " + quantity
            + " 單位｜成交金額 " + amount + " 元｜手續費 " + fee
            + " 元｜支出 " + expense + " 元｜現金 " + account.getCash() + " 元";
    }

    public String sell(String code, int price, int quantity) {
        // R6：先檢查商品，再檢查持倉；拒絕前不修改資料。
        int i = findIndex(code);
        if (i == -1) return "拒絕：查無商品 " + code;
        Holding holding = holdings[i];
        int oldQuantity = holding.getQuantity();
        if (quantity > oldQuantity) return "拒絕：" + code + " 持有數量不足";
        // 輸入契約：price、quantity 均為 1～10000；契約外不處理。
        // 先轉 long 再乘，避免 int 中間乘積溢位。
        long amount = (long) price * quantity;
        long fee = assets[i].calculateFee(amount);
        long tax = assets[i].calculateSellTax(amount);
        long netIncome = amount - fee - tax;
        // 全部賣出直接扣除全部成本；部分賣出依比例四捨五入。
        long allocatedCost;
        if (quantity == oldQuantity) {
            allocatedCost = holding.getTotalCost();
        } else {
            allocatedCost = (holding.getTotalCost() * quantity + oldQuantity / 2L) / oldQuantity;
        }
        long profit = netIncome - allocatedCost;
        // 所有檢查及計算完成才更新持倉、現金、累計損益。
        holding.deductSale(quantity, allocatedCost);
        account.applySale(netIncome, profit);
        // 精確遵守 spec 第 4 節訊息格式，回傳本筆而非累計損益。
        return "成功：賣出 " + code + " " + quantity + " 單位｜成交金額 " + amount
            + " 元｜手續費 " + fee + " 元｜交易稅 " + tax + " 元｜淨收入 " + netIncome
            + " 元｜已實現損益 " + profit + " 元｜現金 " + account.getCash() + " 元";
    }
    // R7：以固定模擬價格計算市值，不使用交易當下的成交單價。
    private long marketValue(int i) {
        return (long) assets[i].getMarketPrice() * holdings[i].getQuantity();
    }

    // 格式化單一持倉；未實現損益不預扣未來的手續費或交易稅。
    private String holdingLine(int i) {
        long value = marketValue(i);
        long cost = holdings[i].getTotalCost();
        return assets[i].getCode() + " " + assets[i].getType() + "「"
            + assets[i].getName() + "」｜數量 " + holdings[i].getQuantity()
            + "｜成本 " + cost + " 元｜市值 " + value
            + " 元｜未實現損益 " + (value - cost) + " 元";
    }

    // US-3：查詢全部持倉。依初始化順序顯示，略過數量為零的商品。
    // 印出並回傳同一份文字，讓測試可以用 equals 比對精確格式。
    public String printHoldings() {
        String result = "";
        long totalValue = 0;
        long unrealizedProfit = 0;
        for (int i = 0; i < holdings.length; i++) {
            if (holdings[i].getQuantity() > 0) {
                // 本行結束後換行，保證摘要永遠在最後一行。
                result += holdingLine(i) + "\n";
                totalValue += marketValue(i);
                unrealizedProfit += marketValue(i) - holdings[i].getTotalCost();
            }
        }
        if (result.equals("")) {
            result = "目前沒有持倉紀錄\n";
        }

        long cash = account.getCash();
        long realizedProfit = account.getRealizedProfit();
        long totalAssets = cash + totalValue;
        long totalProfit = realizedProfit + unrealizedProfit;
        result += "現金 " + cash + " 元｜總市值 " + totalValue
            + " 元｜總資產 " + totalAssets + " 元｜已實現損益 " + realizedProfit
            + " 元｜未實現損益 " + unrealizedProfit + " 元｜總損益 " + totalProfit + " 元";

        System.out.println(result);
        return result;
    }

    // 方法過載：有代號參數時只查指定商品，不印帳戶摘要。
    // 先判斷商品存在，再判斷有無持倉；全程只讀取資料。
    public String printHoldings(String code) {
        int i = findIndex(code);
        String result;
        if (i == -1) {
            result = "拒絕：查無商品 " + code;
        } else if (holdings[i].getQuantity() == 0) {
            result = code + " 目前沒有持倉紀錄";
        } else {
            result = holdingLine(i);
        }
        System.out.println(result);
        return result;
    }

    // 以下唯讀 getter 僅供驗收檢查，不是 US-3 查詢功能。
    public long getCash() { return account.getCash(); }
    public long getRealizedProfit() { return account.getRealizedProfit(); }
    public int getQuantity(String code) { return holdings[findIndex(code)].getQuantity(); }
    public long getTotalCost(String code) { return holdings[findIndex(code)].getTotalCost(); }
}
