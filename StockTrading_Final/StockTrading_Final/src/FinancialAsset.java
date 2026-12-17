// 抽象父類別：集中管理商品資料及整數計費公式。
public abstract class FinancialAsset implements FeePolicy {
    private String code, name;
    private int marketPrice;
    public FinancialAsset(String code, String name, int marketPrice) {
        this.code = code; this.name = name; this.marketPrice = marketPrice;
    }
    public String getCode() { return code; }
    public String getName() { return name; }
    public int getMarketPrice() { return marketPrice; }
    public abstract String getType();
    public abstract int getFeeRate();
    public abstract int getSellTaxRate();
    // 費率以萬分比表示；加半個分母後整除，達到四捨五入。
    public long calculateFee(long amount) {
        return (amount * getFeeRate() + 5000L) / 10000L;
    }
    public long calculateSellTax(long amount) {
        return (amount * getSellTaxRate() + 5000L) / 10000L;
    }
}
