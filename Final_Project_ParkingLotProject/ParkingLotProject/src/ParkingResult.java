// ParkingResult：保存操作是否成功、訊息與應收費用。
public class ParkingResult {
    private boolean success;
    private String message;
    private int fee;

    public ParkingResult(boolean success, String message, int fee) {
        this.success = success;
        this.message = message;
        this.fee = fee;
    }
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public int getFee() { return fee; }
}
