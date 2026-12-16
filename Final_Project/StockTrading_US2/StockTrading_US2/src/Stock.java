// 股票：覆寫父類別費率，交易核心不需要判斷商品類型。
public class Stock extends FinancialAsset {
    public Stock(String code, String name, int marketPrice) {
        super(code, name, marketPrice);
    }
    @Override public String getType() { return "股票"; }
    @Override public int getFeeRate() { return 15; } // 萬分比手續費
    @Override public int getSellTaxRate() { return 30; } // 萬分比賣出稅
}
