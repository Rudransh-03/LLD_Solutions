package HotelManagementSystem.service;

import HotelManagementSystem.util.PaymentStatus;

public interface PaymentService {

    PaymentStatus makePayment(long amount);

    PaymentStatus refundPayment(long amount, String userId);
}
