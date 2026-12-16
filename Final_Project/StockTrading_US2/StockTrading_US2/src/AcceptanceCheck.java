// 每條 AC 使用全新測試帳戶；比對完整訊息及所有相關狀態。
public class AcceptanceCheck {
    private static TradingSystem stockFixture() {
        // 模擬 100 股 × 1000 元 + 150 元買入手續費。
        return new TradingSystem(899850L, new int[] {100,0,0}, new long[] {100150,0,0});
    }
    private static boolean state(TradingSystem s, long cash, long profit,
                                 int stock, long stockCost, int etf, long etfCost,
                                 int bond, long bondCost) {
        return s.getCash() == cash && s.getRealizedProfit() == profit
            && s.getQuantity("2330") == stock && s.getTotalCost("2330") == stockCost
            && s.getQuantity("0050") == etf && s.getTotalCost("0050") == etfCost
            && s.getQuantity("B001") == bond && s.getTotalCost("B001") == bondCost;
    }
    public static boolean ac21() {
        TradingSystem s = stockFixture();
        String result = s.sell("2330", 1100, 100);
        return result.equals("成功：賣出 2330 100 單位｜成交金額 110000 元｜手續費 165 元｜交易稅 330 元｜淨收入 109505 元｜已實現損益 9355 元｜現金 1009355 元")
            && state(s,1009355,9355,0,0,0,0,0,0);
    }
    public static boolean ac22() {
        TradingSystem s = stockFixture();
        String result = s.sell("2330", 1100, 101);
        return result.equals("拒絕：2330 持有數量不足")
            && state(s,899850,0,100,100150,0,0,0,0);
    }
    public static boolean ac23() {
        // ETF 成本 80120 + 100150 = 180270；債券成本 100050。
        // 初始現金 = 1000000 - 180270 - 100050 = 719680。
        TradingSystem s = new TradingSystem(719680L,new int[] {0,2000,100},new long[] {0,180270,100050});
        String etf = s.sell("0050",100,1000);
        boolean first = etf.equals("成功：賣出 0050 1000 單位｜成交金額 100000 元｜手續費 150 元｜交易稅 100 元｜淨收入 99750 元｜已實現損益 9615 元｜現金 819430 元")
            && state(s,819430,9615,0,0,1000,90135,100,100050);
        String bond = s.sell("B001",1000,100);
        return first && bond.equals("成功：賣出 B001 100 單位｜成交金額 100000 元｜手續費 50 元｜交易稅 0 元｜淨收入 99950 元｜已實現損益 -100 元｜現金 919380 元")
            && state(s,919380,9515,0,0,1000,90135,0,0);
    }
    // 額外檢查 R6 與 R8，不增加正式 AC 數目。
    private static boolean extraRules() {
        TradingSystem s = stockFixture();
        boolean rejected = s.sell("XX99",1000,100).equals("拒絕：查無商品 XX99")
            && state(s,899850,0,100,100150,0,0,0,0);
        TradingSystem t = new TradingSystem(999999L,new int[]{2,0,0},new long[]{1,0,0});
        // 1 / 2 = 0.5，第一次分攤 1 元；剩餘全部賣出時成本為 0。
        t.sell("2330", 1000, 1);
        boolean rounding = state(t,1000994,994,1,0,0,0,0,0);
        t.sell("2330",1000,1);
        return rejected && rounding && state(t,1001989,1989,0,0,0,0,0,0);
    }
    public static void main(String[] args) {
        boolean[] results = {ac21(),ac22(),ac23()};
        int passed = 0;
        for (int i = 0; i < results.length; i++) {
            System.out.println("AC-2." + (i+1) + (results[i] ? " PASS" : " FAIL"));
            if (results[i]) passed++;
        }
        boolean extra = extraRules();
        System.out.println("通過 " + passed + " / 3 條");
        System.out.println("額外規則檢查：" + (extra ? "PASS" : "FAIL"));
        System.out.println("US-1、US-3 尚未整合，不列入本階段驗收。");
        if (passed != 3 || !extra) throw new AssertionError("驗收失敗");
    }
}
