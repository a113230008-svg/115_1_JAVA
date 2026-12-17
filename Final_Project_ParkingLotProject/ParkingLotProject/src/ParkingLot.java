import java.util.ArrayList;

// ParkingLot：管理停車清單、入場、離場與查詢。
public class ParkingLot {
    private ArrayList<Vehicle> parkedVehicles;
    private int capacity;

    public ParkingLot() {
        parkedVehicles = new ArrayList<Vehicle>();
        capacity = 5;
    }

    private int indexOfPlate(String plate) {
        for (int i = 0; i < parkedVehicles.size(); i++) {
            if (parkedVehicles.get(i).getPlate().equals(plate)) return i;
        }
        return -1;
    }

    public boolean hasPlate(String plate) { return indexOfPlate(plate) != -1; }
    public int getParkedCount() { return parkedVehicles.size(); }

    public ParkingResult enter(Vehicle vehicle) {
        // R5：先檢查車牌是否已在場內，再檢查停車位是否已滿。
        if (hasPlate(vehicle.getPlate())) {
            return new ParkingResult(false, "拒絕：車輛 " + vehicle.getPlate() + " 已在場內", 0);
        }
        if (parkedVehicles.size() >= capacity) {
            return new ParkingResult(false, "拒絕：停車位已滿", 0);
        }
        parkedVehicles.add(vehicle);
        vehicle.markParked();
        return new ParkingResult(true, "成功：" + vehicle.getPlate() + " " + vehicle.getTypeName() + " 入場", 0);
    }

    public ParkingResult leave(String plate) {
        int index = indexOfPlate(plate);
        if (index == -1) {
            return new ParkingResult(false, "拒絕：車輛 " + plate + " 目前沒有停放", 0);
        }
        Vehicle vehicle = parkedVehicles.remove(index);
        int fee = vehicle.calculateFee();
        vehicle.markLeft();
        return new ParkingResult(true, "成功：" + plate + " 離場，停車 " + vehicle.getParkingHours()
                + " 小時，費用 " + fee + " 元", fee);
    }

    // 過載 1：查詢全部車輛。
    public ArrayList<String> parkedLines() {
        ArrayList<String> lines = new ArrayList<String>();
        for (Vehicle vehicle : parkedVehicles) lines.add(formatVehicle(vehicle));
        return lines;
    }

    // 過載 2：只查詢指定車牌。
    public ArrayList<String> parkedLines(String plate) {
        ArrayList<String> lines = new ArrayList<String>();
        int index = indexOfPlate(plate);
        if (index != -1) lines.add(formatVehicle(parkedVehicles.get(index)));
        return lines;
    }

    public void printParkedVehicles() {
        printLines(parkedLines(), "目前沒有停放車輛");
    }

    public void printParkedVehicles(String plate) {
        printLines(parkedLines(plate), "車輛 " + plate + " 目前沒有停放");
    }

    private String formatVehicle(Vehicle vehicle) {
        return vehicle.getPlate() + "｜" + vehicle.getTypeName() + "｜停車 " + vehicle.getParkingHours() + " 小時";
    }

    private void printLines(ArrayList<String> lines, String emptyMessage) {
        if (lines.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        for (String line : lines) System.out.println(line);
    }
}
