package RestaurantManegementSystem;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.PriorityBlockingQueue;

public class ChefService {
    private final PriorityBlockingQueue<Order> queuedOrders;
    private final PriorityBlockingQueue<Chef> chefs;
    private final PriorityBlockingQueue<Order> preparedOrders;
    private final ExecutorService executorService;

    public ChefService(PriorityBlockingQueue<Order> queuedOrders,
                       PriorityBlockingQueue<Chef> chefs,
                       PriorityBlockingQueue<Order> preparedOrders) {
        this.queuedOrders = queuedOrders;
        this.chefs = chefs;
        this.preparedOrders = preparedOrders;
        this.executorService = Executors.newCachedThreadPool();
    }

    // called from main
    public void prepareOrders() {
        chefs.forEach(chef -> executorService.submit(() -> {
            while (true) {
                try {
                    Order order = queuedOrders.take();
                    System.out.println("Chef: " + chef.getChefId() + " preparing: " + order.getOrderId());
                    preparedOrders.add(order); // hand off to waiter
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }));
    }
}