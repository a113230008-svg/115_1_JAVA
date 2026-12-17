// 債券：覆寫父類別費率，交易核心不需要判斷商品類型。
public class Bond extends FinancialAsset {
    public Bond(String code, String name, int marketPrice) {
        super(code, name, marketPrice);
    }
    @Override public String getType() { return "債券"; }
    @Override public int getFeeRate() { return 5; } // 萬分比手續費
    @Override public int getSellTaxRate() { return 0; } // 萬分比賣出稅
}
