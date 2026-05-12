package ConcertBookingSystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static ConcertBookingSystem.SeatCategory.*;
import static ConcertBookingSystem.SeatStatus.AVAILABLE;

public class ConcertBookingSystem {

    //Map<ArtistId, List<Convert>> artistIdVsConcerts --> not implementing for now
    //Map<UserId, List<Booking>> userIdVsBookings --> not implementing for now
    // Map<String, List<Concert>> venueIdVsConcerts = new ConcurrentHashMap<>(); --> not using for now

    private static Map<String, Seat> seatIdVsSeat = new HashMap<>();
    private static Map<String, Concert> concertIdVsConcert = new ConcurrentHashMap<>();
    private static Map<String, Customer> customerIdVsCustomer = new HashMap<>();
    private static Map<String, Booking> bookingIdVsBooking = new ConcurrentHashMap<>();
    private static final PaymentService paymentService = new PaymentService();
    private static final BookingService bookingService = new BookingService(customerIdVsCustomer, concertIdVsConcert, seatIdVsSeat, paymentService, bookingIdVsBooking);

    public static void main(String[] args) {
        addConcerts();
        addCustomers();
        ExecutorService executorService = Executors.newFixedThreadPool(5);
        for (int i = 0; i < 5; i++) {
            int finalI = i;
            executorService.submit(() -> {
                bookingService.addTicketBookingRequest("concert0", SILVER, "customer" + finalI, "seatconcert0SILVER0");
            });
        }
        bookingService.bookTicket();
    }

    private static void addConcerts() {
        for (int i = 0; i < 2; i++) {
            String concertId = "concert" + i;
            Map<String, List<Seat>> concertIdVsSeatCategoryVsSeats = new ConcurrentHashMap<>();
            addSeatMap(concertId, concertIdVsSeatCategoryVsSeats, SILVER);
            addSeatMap(concertId, concertIdVsSeatCategoryVsSeats, GOLD);
            addSeatMap(concertId, concertIdVsSeatCategoryVsSeats, DIAMOND);
            Concert concert = new Concert(concertId, "a" + i, new Venue("v" + i, 23L, 24L), 1778559930574L, concertIdVsSeatCategoryVsSeats);
            concertIdVsConcert.put(concertId, concert);
        }
    }

    private static void addSeatMap(String concertId, Map<String, List<Seat>> concertIdVsSeatCategoryVsSeats, SeatCategory category) {
        String key = concertId + "__" + category;
        List<Seat> seats = new ArrayList<>();
        for (int j = 0; j < 5; j++) {
            Seat seat = new Seat("seat" + concertId + category + "j", category, AVAILABLE);
            seats.add(seat);
            seatIdVsSeat.put(seat.getSeatId(), seat);
        }
        concertIdVsSeatCategoryVsSeats.put(key, seats);
    }

    private static void addCustomers() {
        for (int i = 0; i < 5; i++) {
            String customerId = "customer" + i;
            Customer customer = new Customer("customer" + i, "John" + i, "john" + i + "@gmail.com");
            customerIdVsCustomer.put(customerId, customer);
        }
    }

}
