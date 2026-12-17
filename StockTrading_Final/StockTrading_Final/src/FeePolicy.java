// 所有金融商品共用的計費契約。
public interface FeePolicy {
    long calculateFee(long amount);
    long calculateSellTax(long amount);
}
