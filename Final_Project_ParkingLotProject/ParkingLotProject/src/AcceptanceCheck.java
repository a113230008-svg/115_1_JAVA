// AcceptanceCheck：每個 AC 對應一個檢查方法；只用 if 與 boolean 驗收。
public class AcceptanceCheck {
    private static int passed = 0;
    private static int total = 0;

    public static void main(String[] args) {
        System.out.println("=== 校園停車場管理系統 驗收檢查（spec v1.1）===");
        ac11(); ac12(); ac13(); ac14(); ac15();
        ac21(); ac22(); ac23();
        ac31(); ac32(); ac33();
        ac41(); ac42();
        System.out.println("=== 通過 " + passed + " / " + total + " 條 ===");
    }

    private static void check(String id, String description, boolean condition) {
        total++;
        if (condition) {
            passed++;
            System.out.println("PASS " + id + " " + description);
        } else {
            System.out.println("FAIL " + id + " " + description);
        }
    }

    private static ParkingLot newLot() { return new ParkingLot(); }

    private static void ac11() {
        ParkingLot lot = newLot();
        Car car = new Car("ABC-1234", 1);
        ParkingResult result = lot.enter(car);
        check("AC-1.1", "汽車入場成功並更新狀態", result.isSuccess() && lot.getParkedCount() == 1 && car.isParked());
    }
    private static void ac12() {
        ParkingLot lot = newLot();
        ParkingResult result = lot.enter(new Motorcycle("BCA-5678", 2));
        check("AC-1.2", "機車入場成功", result.isSuccess() && lot.getParkedCount() == 1);
    }
    private static void ac13() {
        ParkingLot lot = newLot();
        lot.enter(new Car("ABC-1234", 1));
        ParkingResult result = lot.enter(new Car("ABC-1234", 2));
        check("AC-1.3", "重複車牌拒絕且資料不變", !result.isSuccess()
                && result.getMessage().equals("拒絕：車輛 ABC-1234 已在場內") && lot.getParkedCount() == 1);
    }
    private static void ac14() {
        ParkingLot lot = newLot();
        lot.enter(new Car("A-0001", 1)); lot.enter(new Car("A-0002", 1));
        lot.enter(new Car("A-0003", 1)); lot.enter(new Car("A-0004", 1));
        lot.enter(new Car("A-0005", 1));
        ParkingResult result = lot.enter(new Car("A-0006", 1));
        check("AC-1.4", "第六台車被拒絕且停放數維持五台", !result.isSuccess()
                && result.getMessage().equals("拒絕：停車位已滿") && lot.getParkedCount() == 5);
    }
    private static void ac15() {
        ParkingLot lot = newLot();
        lot.enter(new Car("A-0001", 1)); lot.enter(new Car("A-0002", 1));
        lot.enter(new Car("A-0003", 1)); lot.enter(new Car("A-0004", 1));
        lot.enter(new Car("A-0005", 1));
        ParkingResult result = lot.enter(new Car("A-0001", 2));
        check("AC-1.5", "車位已滿且車牌重複時優先回報重複車牌", !result.isSuccess()
                && result.getMessage().equals("拒絕：車輛 A-0001 已在場內") && lot.getParkedCount() == 5);
    }
    private static void ac21() {
        ParkingLot lot = newLot(); lot.enter(new Car("ABC-1234", 2));
        ParkingResult result = lot.leave("ABC-1234");
        check("AC-2.1", "汽車兩小時費用為七十元", result.isSuccess() && result.getFee() == 70
                && lot.getParkedCount() == 0);
    }
    private static void ac22() {
        ParkingLot lot = newLot(); lot.enter(new Motorcycle("BCA-5678", 3));
        ParkingResult result = lot.leave("BCA-5678");
        check("AC-2.2", "機車三小時費用為四十元", result.isSuccess() && result.getFee() == 40);
    }
    private static void ac23() {
        ParkingLot lot = newLot();
        ParkingResult result = lot.leave("ABC-1234");
        check("AC-2.3", "不存在場內的車輛不能離場", !result.isSuccess()
                && result.getMessage().equals("拒絕：車輛 ABC-1234 目前沒有停放") && lot.getParkedCount() == 0);
    }
    private static void ac31() {
        ParkingLot lot = newLot();
        lot.enter(new Car("ABC-1234", 1)); lot.enter(new Motorcycle("BCA-5678", 2));
        check("AC-3.1", "查詢全部依入場順序回傳兩行", lot.parkedLines().size() == 2
                && lot.parkedLines().get(0).startsWith("ABC-1234")
                && lot.parkedLines().get(1).startsWith("BCA-5678"));
    }
    private static void ac32() {
        ParkingLot lot = newLot();
        lot.enter(new Car("ABC-1234", 1)); lot.enter(new Motorcycle("BCA-5678", 2));
        check("AC-3.2", "依車牌查詢只回傳指定車輛", lot.parkedLines("ABC-1234").size() == 1
                && lot.parkedLines("ABC-1234").get(0).startsWith("ABC-1234"));
    }
    private static void ac33() {
        ParkingLot lot = newLot();
        check("AC-3.3", "目前沒有停放車輛", lot.parkedLines().isEmpty());
    }
    private static void ac41() {
        ParkingLot lot = newLot();
        ElectricCar electric = new ElectricCar("EV-8888", 2);
        ParkingResult result = lot.enter(electric);
        check("AC-4.1", "新增電動車可入場且種類正確", result.isSuccess()
                && result.getMessage().equals("成功：EV-8888 電動車 入場") && lot.getParkedCount() == 1);
    }
    private static void ac42() {
        ParkingLot lot = newLot();
        lot.enter(new ElectricCar("EV-8888", 2));
        ParkingResult result = lot.leave("EV-8888");
        check("AC-4.2", "電動車兩小時費用為五十元", result.isSuccess() && result.getFee() == 50);
    }
}
