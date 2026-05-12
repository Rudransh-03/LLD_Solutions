package ConcertBookingSystem;

public class Venue {

    private String venueId;
    private long latitude;
    private long longitude;

    public Venue(String venueId, long latitude, long longitude) {
        this.venueId = venueId;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getVenueId() {
        return venueId;
    }

    public void setVenueId(String venueId) {
        this.venueId = venueId;
    }

    public long getLatitude() {
        return latitude;
    }

    public void setLatitude(long latitude) {
        this.latitude = latitude;
    }

    public long getLongitude() {
        return longitude;
    }

    public void setLongitude(long longitude) {
        this.longitude = longitude;
    }
}
