package RestaurantManegementSystem;

public class Food {

    private String foodId;
    private long timeToPrepare;

    public Food(String foodId, long timeToPrepare) {
        this.foodId = foodId;
        this.timeToPrepare = timeToPrepare;
    }

    public String getFoodId() {
        return foodId;
    }

    public void setFoodId(String foodId) {
        this.foodId = foodId;
    }

    public long getTimeToPrepare() {
        return timeToPrepare;
    }

    public void setTimeToPrepare(long timeToPrepare) {
        this.timeToPrepare = timeToPrepare;
    }
}
