// Car：一般汽車，基本費 30 元，每小時 20 元。
public class Car extends Vehicle {
    public Car(String plate, int parkingHours) { super(plate, parkingHours); }
    @Override public String getTypeName() { return "汽車"; }
    @Override public int getBaseFee() { return 30; }
    @Override public int getHourlyFee() { return 20; }
}
