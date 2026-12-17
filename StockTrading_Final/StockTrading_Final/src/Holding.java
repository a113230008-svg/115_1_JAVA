// 一種商品對應一筆持倉，成本包含原買入手續費。
public class Holding {
    private FinancialAsset asset;
    private int quantity;
    private long totalCost;
    public Holding(FinancialAsset asset, int quantity, long totalCost) {
        this.asset = asset; this.quantity = quantity; this.totalCost = totalCost;
    }
    public FinancialAsset getAsset() { return asset; }
    public int getQuantity() { return quantity; }
    public long getTotalCost() { return totalCost; }
    // 買入成功後，合併同商品持有數量與總成本。
    public void addPurchase(int boughtQuantity, long expense) {
        quantity += boughtQuantity;
        totalCost += expense;
    }
    // 只有交易檢查通過才呼叫；本方法不處理買入。
    public void deductSale(int soldQuantity, long allocatedCost) {
        quantity -= soldQuantity;
        totalCost -= allocatedCost;
    }
}
