// 只展示 US-2：使用預先建立的模擬持倉，不呼叫買入。
public class Main {
    public static void main(String[] args) {
        TradingSystem system = new TradingSystem(899850L,new int[]{100,0,0},new long[]{100150,0,0});
        System.out.println("=== US-2 賣出展示 ===");
        System.out.println(system.sell("2330",1100,101));
        System.out.println(system.sell("2330",1100,100));
        System.out.println(system.sell("2330",1100,1));
    }
}
