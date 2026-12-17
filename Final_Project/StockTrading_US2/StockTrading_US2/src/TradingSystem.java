// US-2 核心：僅提供賣出功能，不實作買入或投資組合查詢。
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
    // 以下唯讀 getter 僅供驗收檢查，不是 US-3 查詢功能。
    public long getCash() { return account.getCash(); }
    public long getRealizedProfit() { return account.getRealizedProfit(); }
    public int getQuantity(String code) { return holdings[findIndex(code)].getQuantity(); }
    public long getTotalCost(String code) { return holdings[findIndex(code)].getTotalCost(); }
}
