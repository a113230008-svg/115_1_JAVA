// 主控台展示三個使用者故事。依規格，直接傳入模擬交易參數。
public class Main {
    public static void main(String[] args) {
        TradingSystem system = new TradingSystem();
        System.out.println("========== 股票模擬交易管理系統 ==========");
        System.out.println("初始現金：" + system.getCash() + " 元");
        System.out.println("\n【US-1 買入】");
        System.out.println(system.buy("0050",80,1000));
        System.out.println(system.buy("2330",1000,100));
        System.out.println("\n【US-3 查詢全部】");
        system.printHoldings();
        System.out.println("\n【US-2 賣出】");
        System.out.println(system.sell("2330",1100,101)); // 持倉不足
        System.out.println(system.sell("2330",1100,100)); // 全數賣出
        System.out.println("\n【US-3 查詢指定商品】");
        system.printHoldings("2330");
        system.printHoldings("0050");
        System.out.println("\n【交易後的投資組合】");
        system.printHoldings();
    }
}
