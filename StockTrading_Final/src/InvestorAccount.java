// 封裝現金與累計已實現損益。
public class InvestorAccount {
    private long cash, realizedProfit;
    public InvestorAccount(long cash, long realizedProfit) {
        this.cash = cash; this.realizedProfit = realizedProfit;
    }
    public long getCash() { return cash; }
    public long getRealizedProfit() { return realizedProfit; }
    // 買入只扣現金，不改變累計已實現損益。
    public void applyPurchase(long expense) {
        cash -= expense;
    }
    // 賣出成功才更新；損益可能為負數。
    public void applySale(long netIncome, long profit) {
        cash += netIncome;
        realizedProfit += profit;
    }
}
