// ETF：覆寫父類別費率，交易核心不需要判斷商品類型。
public class ETF extends FinancialAsset {
    public ETF(String code, String name, int marketPrice) {
        super(code, name, marketPrice);
    }
    @Override public String getType() { return "ETF"; }
    @Override public int getFeeRate() { return 15; } // 萬分比手續費
    @Override public int getSellTaxRate() { return 10; } // 萬分比賣出稅
}
