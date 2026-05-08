package HotelManagementSystem.util;

import HotelManagementSystem.service.CardPaymentService;
import HotelManagementSystem.service.PaymentService;
import HotelManagementSystem.service.UPIPaymentService;

import static HotelManagementSystem.util.PaymentStrategy.UPI;

public class PaymentFactory {

    public static PaymentService getPaymentService(PaymentStrategy strategy) {
        if(strategy.equals(UPI)) return new UPIPaymentService();
        else return new CardPaymentService();
    }
}
