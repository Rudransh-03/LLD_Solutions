package RestaurantManegementSystem;

public class Waiter {

    private String waiterId;
    private WaiterStatus waiterStatus;

    public Waiter(String waiterId, WaiterStatus waiterStatus) {
        this.waiterId = waiterId;
        this.waiterStatus = waiterStatus;
    }

    public String getWaiterId() {
        return waiterId;
    }

    public void setWaiterId(String waiterId) {
        this.waiterId = waiterId;
    }

    public WaiterStatus getWaiterStatus() {
        return waiterStatus;
    }

    public void setWaiterStatus(WaiterStatus waiterStatus) {
        this.waiterStatus = waiterStatus;
    }
}
