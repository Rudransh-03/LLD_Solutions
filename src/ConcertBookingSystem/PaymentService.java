package ConcertBookingSystem;

import static ConcertBookingSystem.PaymentStatus.SUCCESS;

public class PaymentService {

    public PaymentStatus makePayment(long amount) {
        System.out.println("Made payment for amount: " + amount);
        return SUCCESS;
    }

    public PaymentStatus makeRefund(long amount) {
        System.out.println("Made refund for amount: " + amount);
        return SUCCESS;
    }
}
