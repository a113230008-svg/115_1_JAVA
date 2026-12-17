// ElectricCar：v1.1 新增的電動車；只需新增子類別，不必修改 ParkingLot。
public class ElectricCar extends Vehicle {
    public ElectricCar(String plate, int parkingHours) { super(plate, parkingHours); }
    @Override public String getTypeName() { return "電動車"; }
    @Override public int getBaseFee() { return 20; }
    @Override public int getHourlyFee() { return 15; }
}
