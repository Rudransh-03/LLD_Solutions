package RestaurantManegementSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.PriorityBlockingQueue;

public class OrderService {

    private final WaiterService waiterService;
    private final PriorityBlockingQueue<Order> queuedOrders;
    private final PriorityBlockingQueue<Order> preparedOrders;
    ExecutorService executorService;

    public OrderService(WaiterService waiterService, PriorityBlockingQueue<Order> queuedOrders, PriorityBlockingQueue<Order> preparedOrders) {
        this.waiterService = waiterService;
        this.queuedOrders = queuedOrders;
        this.preparedOrders = preparedOrders;
        this.executorService= Executors.newCachedThreadPool();
    }

    public void placeOrder(Order order) throws InterruptedException {
        Waiter waiter = waiterService.getTakeOrderWaiter();
        System.out.println("Waiter took order");
        queuedOrders.add(order);
        waiterService.addToServeOrderQueue(waiter);
    }

    public void startServing() {
        List<Waiter> waiters = new ArrayList<>(waiterService.getServeOrderWaiters()); // snapshot fix
        waiters.forEach(waiter -> executorService.submit(() -> {
            while (true) {
                try {
                    Order order = preparedOrders.take();
                    Waiter w = waiterService.getServeOrdersWaiter();
                    System.out.println("Waiter: " + w.getWaiterId() + " serving: " + order.getOrderId());
                    waiterService.addToTakeOrderQueue(w);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }));
    }
}