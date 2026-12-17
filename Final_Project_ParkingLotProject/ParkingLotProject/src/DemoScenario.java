// DemoScenario：展示一般使用流程。
public class DemoScenario {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot();
        System.out.println(lot.enter(new Car("ABC-1234", 2)).getMessage());
        System.out.println(lot.enter(new Motorcycle("BCA-5678", 3)).getMessage());
        System.out.println("--- 目前停放車輛 ---");
        lot.printParkedVehicles();
        System.out.println("--- 汽車離場 ---");
        System.out.println(lot.leave("ABC-1234").getMessage());
        System.out.println("--- 依車牌查詢 ---");
        lot.printParkedVehicles("BCA-5678");
    }
}
