package HotelManagementSystem.service;

import HotelManagementSystem.util.PaymentStatus;

public class CardPaymentService implements PaymentService{

    @Override
    public PaymentStatus makePayment(long amount) {
        System.out.println("Payment done using card for amount: " + amount);
        return PaymentStatus.SUCCESS;
    }

    @Override
    public PaymentStatus refundPayment(long amount, String userId) {
        System.out.println("REFUND successful to user: " + userId + " of amount: " + amount);
        return PaymentStatus.SUCCESS;
    }
}
