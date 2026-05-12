package ConcertBookingSystem;

import java.util.List;
import java.util.Map;

public class Concert {

    private String concertId;
    private String artistId;
    private Venue venue;
    private long concertDateTimeMillis;
    private Map<String, List<Seat>> concertIdVsSeatCategoryVsSeats;

    public Concert(String concertId, String artistId, Venue venue, long concertDateTimeMillis, Map<String, List<Seat>> seatMap) {
        this.concertId = concertId;
        this.artistId = artistId;
        this.venue = venue;
        this.concertDateTimeMillis = concertDateTimeMillis;
        this.concertIdVsSeatCategoryVsSeats = seatMap;
    }

    public String getConcertId() {
        return concertId;
    }

    public void setConcertId(String concertId) {
        this.concertId = concertId;
    }

    public String getArtistId() {
        return artistId;
    }

    public void setArtistId(String artistId) {
        this.artistId = artistId;
    }

    public Venue getVenue() {
        return venue;
    }

    public void setVenue(Venue venue) {
        this.venue = venue;
    }

    public long getConcertDateTimeMillis() {
        return concertDateTimeMillis;
    }

    public void setConcertDateTimeMillis(long concertDateTimeMillis) {
        this.concertDateTimeMillis = concertDateTimeMillis;
    }

    public Map<String, List<Seat>> getConcertIdVsSeatCategoryVsSeats() {
        return concertIdVsSeatCategoryVsSeats;
    }

    public void setConcertIdVsSeatCategoryVsSeats(Map<String, List<Seat>> concertIdVsSeatCategoryVsSeats) {
        this.concertIdVsSeatCategoryVsSeats = concertIdVsSeatCategoryVsSeats;
    }
}
