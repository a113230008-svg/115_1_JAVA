// 每條 AC 使用全新測試帳戶；比對完整訊息及所有相關狀態。
public class AcceptanceCheck {
    private static TradingSystem stockFixture() {
        // 現由真正的 US-1 買入建立 US-2 測試前提。
        TradingSystem s = new TradingSystem();
        s.buy("2330", 1000, 100);
        return s;
    }
    private static boolean state(TradingSystem s, long cash, long profit,
                                 int stock, long stockCost, int etf, long etfCost,
                                 int bond, long bondCost) {
        return s.getCash() == cash && s.getRealizedProfit() == profit
            && s.getQuantity("2330") == stock && s.getTotalCost("2330") == stockCost
            && s.getQuantity("0050") == etf && s.getTotalCost("0050") == etfCost
            && s.getQuantity("B001") == bond && s.getTotalCost("B001") == bondCost;
    }
    // AC-1.1：兩次買入，確認每次訊息、現金與合併成本。
    public static boolean ac11() {
        TradingSystem s = new TradingSystem();
        String first = s.buy("2330", 1000, 100);
        boolean firstOK = first.equals("成功：買入 2330 100 單位｜成交金額 100000 元｜手續費 150 元｜支出 100150 元｜現金 899850 元")
            && state(s,899850,0,100,100150,0,0,0,0);
        String second = s.buy("2330", 1200, 100);
        return firstOK && second.equals("成功：買入 2330 100 單位｜成交金額 120000 元｜手續費 180 元｜支出 120180 元｜現金 779670 元")
            && state(s,779670,0,200,220330,0,0,0,0);
    }
    // AC-1.2：連手續費一起計算，資金不足時資料保持原樣。
    public static boolean ac12() {
        TradingSystem s = new TradingSystem();
        return s.buy("2330",1000,1000).equals("拒絕：資金不足")
            && state(s,1000000,0,0,0,0,0,0,0);
    }
    // AC-1.3：即使資金也不足，仍須先回報查無商品。
    public static boolean ac13() {
        TradingSystem s = new TradingSystem();
        return s.buy("XX99",2000,1000).equals("拒絕：查無商品 XX99")
            && state(s,1000000,0,0,0,0,0,0,0);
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
        TradingSystem s = new TradingSystem();
        s.buy("0050",80,1000);
        s.buy("0050",100,1000);
        s.buy("B001",1000,100);
        if (!state(s,719680,0,0,0,2000,180270,100,100050)) return false;
        String etf = s.sell("0050",100,1000);
        boolean first = etf.equals("成功：賣出 0050 1000 單位｜成交金額 100000 元｜手續費 150 元｜交易稅 100 元｜淨收入 99750 元｜已實現損益 9615 元｜現金 819430 元")
            && state(s,819430,9615,0,0,1000,90135,100,100050);
        String bond = s.sell("B001",1000,100);
        return first && bond.equals("成功：賣出 B001 100 單位｜成交金額 100000 元｜手續費 50 元｜交易稅 0 元｜淨收入 99950 元｜已實現損益 -100 元｜現金 919380 元")
            && state(s,919380,9515,0,0,1000,90135,0,0);
    }
    // AC-3.1～3.2 共用前提：先買 ETF，再買股票。
    // 顯示順序必須依商品陣列而非買入時間。
    private static TradingSystem portfolioFixture() {
        TradingSystem s = new TradingSystem();
        s.buy("0050",80,1000);
        s.buy("2330",1000,100);
        return s;
    }

    // AC-3.1：比對兩筆持倉與完整帳戶摘要，並檢查查詢不修改狀態。
    public static boolean ac31() {
        TradingSystem s = portfolioFixture();
        if (!state(s,819730,0,100,100150,1000,80120,0,0)) return false;
        String result = s.printHoldings();
        String expected = "2330 股票「台積電」｜數量 100｜成本 100150 元｜市值 110000 元｜未實現損益 9850 元\n"
            + "0050 ETF「台灣50」｜數量 1000｜成本 80120 元｜市值 100000 元｜未實現損益 19880 元\n"
            + "現金 819730 元｜總市值 210000 元｜總資產 1029730 元｜已實現損益 0 元｜未實現損益 29730 元｜總損益 29730 元";
        return result.equals(expected) && state(s,819730,0,100,100150,1000,80120,0,0);
    }

    // AC-3.2：只顯示指定股票，不能顯示 ETF 或帳戶摘要。
    public static boolean ac32() {
        TradingSystem s = portfolioFixture();
        String result = s.printHoldings("2330");
        return result.equals("2330 股票「台積電」｜數量 100｜成本 100150 元｜市值 110000 元｜未實現損益 9850 元")
            && state(s,819730,0,100,100150,1000,80120,0,0);
    }

    // AC-3.3：空帳戶全部查詢仍顯示摘要，指定查詢只顯示提示。
    public static boolean ac33() {
        TradingSystem s = new TradingSystem();
        String result = s.printHoldings();
        boolean allOK = result.equals("目前沒有持倉紀錄\n"
            + "現金 1000000 元｜總市值 0 元｜總資產 1000000 元｜已實現損益 0 元｜未實現損益 0 元｜總損益 0 元")
            && state(s,1000000,0,0,0,0,0,0,0);
        String specified = s.printHoldings("2330");
        return allOK && specified.equals("2330 目前沒有持倉紀錄")
            && state(s,1000000,0,0,0,0,0,0,0);
    }

    // 補充：查不存在的商品、清空持倉後的摘要，以及正負損益合計。
    private static boolean extraQueryRules() {
        TradingSystem s = stockFixture();
        boolean unknown = s.printHoldings("XX99").equals("拒絕：查無商品 XX99")
            && state(s,899850,0,100,100150,0,0,0,0);
        s.sell("2330",1100,100);
        boolean sold = s.printHoldings("2330").equals("2330 目前沒有持倉紀錄")
            && s.printHoldings().equals("目前沒有持倉紀錄\n"
                + "現金 1009355 元｜總市值 0 元｜總資產 1009355 元｜已實現損益 9355 元｜未實現損益 0 元｜總損益 9355 元");
        s.buy("0050",120,1000);
        boolean mixed = s.printHoldings().equals(
            "0050 ETF「台灣50」｜數量 1000｜成本 120180 元｜市值 100000 元｜未實現損益 -20180 元\n"
            + "現金 889175 元｜總市值 100000 元｜總資產 989175 元｜已實現損益 9355 元｜未實現損益 -20180 元｜總損益 -10825 元")
            && state(s,889175,9355,0,0,1000,120180,0,0);
        return unknown && sold && mixed;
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
        // 買入支出剛好等於 100 萬時仍可成交。
        TradingSystem exact = new TradingSystem();
        boolean equalCash = exact.buy("B001",9995,100).startsWith("成功：")
            && state(exact,0,0,0,0,0,0,100,1000000);
        return rejected && rounding && equalCash && state(t,1001989,1989,0,0,0,0,0,0);
    }
    public static void main(String[] args) {
        boolean[] results = {ac11(),ac12(),ac13(),ac21(),ac22(),ac23(),ac31(),ac32(),ac33()};
        String[] ids = {"AC-1.1","AC-1.2","AC-1.3","AC-2.1","AC-2.2","AC-2.3","AC-3.1","AC-3.2","AC-3.3"};
        int passed = 0;
        for (int i = 0; i < results.length; i++) {
            System.out.println(ids[i] + (results[i] ? " PASS" : " FAIL"));
            if (results[i]) passed++;
        }
        boolean extra = extraRules() && extraQueryRules();
        System.out.println("通過 " + passed + " / 9 條");
        System.out.println("額外規則檢查：" + (extra ? "PASS" : "FAIL"));
        if (passed != 9 || !extra) throw new AssertionError("驗收失敗");
    }
}
