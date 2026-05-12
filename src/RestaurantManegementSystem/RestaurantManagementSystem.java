package RestaurantManegementSystem;

import java.util.concurrent.PriorityBlockingQueue;

public class RestaurantManagementSystem {

    PriorityBlockingQueue<Waiter> waiters = new PriorityBlockingQueue<>();
    PriorityBlockingQueue<Chef> chefs = new PriorityBlockingQueue<>();
    private PriorityBlockingQueue<Order> queuedOrders = new PriorityBlockingQueue<>();
    private PriorityBlockingQueue<Order> preparedOrders = new PriorityBlockingQueue<>();

    public static void main(String[] args) {

        // This is dummy code only for waiter-order flow. Refer before coding part for more details: https://claude.ai/chat/92dc72a1-36d6-4ac7-b8ee-34cdca41c764

    }
}
