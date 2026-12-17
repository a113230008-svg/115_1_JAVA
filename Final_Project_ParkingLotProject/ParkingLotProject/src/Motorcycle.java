// Motorcycle：機車，基本費 10 元，每小時 10 元。
public class Motorcycle extends Vehicle {
    public Motorcycle(String plate, int parkingHours) { super(plate, parkingHours); }
    @Override public String getTypeName() { return "機車"; }
    @Override public int getBaseFee() { return 10; }
    @Override public int getHourlyFee() { return 10; }
}
