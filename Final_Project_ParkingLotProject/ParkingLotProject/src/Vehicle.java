// Vehicle：所有車輛共用的抽象父類別。
public abstract class Vehicle {
    private String plate;
    private int parkingHours;
    private boolean parked;

    public Vehicle(String plate, int parkingHours) {
        this.plate = plate;
        this.parkingHours = parkingHours;
        this.parked = false;
    }

    public String getPlate() { return plate; }
    public int getParkingHours() { return parkingHours; }
    public boolean isParked() { return parked; }
    public void markParked() { parked = true; }
    public void markLeft() { parked = false; }

    public abstract String getTypeName();
    public abstract int getBaseFee();
    public abstract int getHourlyFee();

    public int calculateFee() {
        return getBaseFee() + parkingHours * getHourlyFee();
    }

    public String getLabel() {
        return plate + " " + getTypeName();
    }
}
