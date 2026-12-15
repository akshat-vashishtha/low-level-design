package org.learning.designpatterns.creational;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

public class ObjectPoolDemo {

    public static void main(String[] args) {
        Supplier<Connection> create = () ->  new Connection();
        ObjectPool<Connection> objectPool = new ObjectPool<>(2, create);
        ExecutorService executorService = Executors.newFixedThreadPool(5);

        for (int i = 1; i <= 5; i++) {
            int id = i;
            executorService.submit(() -> {
                Connection connection = null;
                try {
                    connection = objectPool.borrow();
                    connection.executeQuery("SELECT * FROM USERS WHERE ID = " + id);
                } catch (InterruptedException interruptedException) {
                    System.out.println("Exception Occurred " + interruptedException);
                } finally {
                    if (connection != null) {
                        objectPool.release(connection);
                    }
                }
            });
        }
        executorService.shutdown();
    }

}

class ObjectPool<T> {
    private final int capacity;
    private final BlockingQueue<T> pool;

    public ObjectPool(int capacity, Supplier<T> create) {
        this.capacity = capacity;
        pool = new LinkedBlockingQueue<>(capacity);

        for (int i = 0; i < capacity; i++) {
            pool.offer(create.get());
        }
    }

    public T borrow() throws InterruptedException {
        return pool.take();
    }

    public T borrow(long timeout, TimeUnit timeUnit) throws InterruptedException {
        return pool.poll(timeout, timeUnit);
    }

    public void release(T obj) {
        if (obj == null) {
            return;
        }
        pool.offer(obj);
    }

    public int getAvailableObjects() {
        return  pool.size();
    }

    public int getCapacity() {
        return capacity;
    }
}

class Connection {
    private static final AtomicInteger ID_GENERATOR = new AtomicInteger(1);
    private final String connectionId;

    public Connection() {
        this.connectionId = "Conn-" + ID_GENERATOR.getAndIncrement();
        System.out.println("Creating expensive resource: " + this.connectionId);
    }

    public String getConnectionId() {
        return connectionId;
    }

    public void executeQuery(String sql) {
        System.out.println("Executing [" + sql + "] on " + connectionId);
        try {
            // Simulate database latency
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}