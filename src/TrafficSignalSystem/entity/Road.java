package TrafficSignalSystem.entity;

public class Road {

    private String roadId;

    public Road(String roadId) {
        this.roadId = roadId;
    }

    public String getRoadId() {
        return roadId;
    }

    public void setRoadId(String roadId) {
        this.roadId = roadId;
    }
}
