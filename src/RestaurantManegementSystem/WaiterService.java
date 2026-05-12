package RestaurantManegementSystem;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.PriorityBlockingQueue;

public class WaiterService {

    PriorityBlockingQueue<Waiter> takeOrderWaiters;
    PriorityBlockingQueue<Waiter> serveOrderWaiters;
    ExecutorService executorService;

    public WaiterService(PriorityBlockingQueue<Waiter> takeOrderWaiters, PriorityBlockingQueue<Waiter> serveOrderWaiters) {
        this.takeOrderWaiters = takeOrderWaiters;
        this.serveOrderWaiters = serveOrderWaiters;
        this.executorService = Executors.newCachedThreadPool();
    }

    public Waiter getTakeOrderWaiter() throws InterruptedException {
        return takeOrderWaiters.take();
    }

    public Waiter getServeOrdersWaiter() throws InterruptedException {
        return serveOrderWaiters.take();
    }

    public void addToTakeOrderQueue(Waiter waiter) {
        takeOrderWaiters.add(waiter);
    }

    public void addToServeOrderQueue(Waiter waiter) {
        serveOrderWaiters.add(waiter);
    }

    public PriorityBlockingQueue<Waiter> getServeOrderWaiters() {
        return this.serveOrderWaiters;
    }
}
