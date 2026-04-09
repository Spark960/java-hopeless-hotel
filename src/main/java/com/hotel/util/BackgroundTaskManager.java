package com.hotel.util;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Background task manager demonstrating Week 3 and Week 4 concepts:
 * - Thread creation using Thread class and Runnable interface
 * - Thread lifecycle (sleep, join, yield)
 * - Synchronization using locks
 * - Thread-safe operations
 */
public class BackgroundTaskManager {
    private static final BackgroundTaskManager INSTANCE = new BackgroundTaskManager();
    
    // Thread pool for background tasks
    private final ExecutorService executorService;
    
    // Atomic counter for thread-safe operations
    private final AtomicInteger taskCounter;
    
    // Reentrant lock for synchronization
    private final ReentrantLock lock;
    
    // Shared resource for demonstration
    private volatile boolean isRunning;
    
    // Private constructor for singleton
    private BackgroundTaskManager() {
        this.executorService = Executors.newFixedThreadPool(4);
        this.taskCounter = new AtomicInteger(0);
        this.lock = new ReentrantLock();
        this.isRunning = true;
    }
    
    public static BackgroundTaskManager getInstance() {
        return INSTANCE;
    }
    
    /**
     * Method demonstrating thread creation using Runnable interface
     */
    public Future<?> submitTask(Runnable task) {
        return executorService.submit(() -> {
            lock.lock();
            try {
                int taskId = taskCounter.incrementAndGet();
                System.out.println("Starting task " + taskId + " in thread: " + Thread.currentThread().getName());
                
                // Demonstrate thread lifecycle
                try {
                    Thread.sleep(100); // sleep() method
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt(); // Restore interrupted status
                    System.err.println("Task " + taskId + " was interrupted");
                }
                
                task.run();
                
                System.out.println("Completed task " + taskId + " in thread: " + Thread.currentThread().getName());
            } finally {
                lock.unlock();
            }
        });
    }
    
    /**
     * Method demonstrating thread creation using Thread class
     */
    public Thread createCustomThread(Runnable task, String threadName) {
        Thread thread = new Thread(() -> {
            System.out.println("Custom thread " + threadName + " started: " + Thread.currentThread().getName());
            
            // Demonstrate yield()
            Thread.yield();
            
            try {
                task.run();
            } finally {
                System.out.println("Custom thread " + threadName + " completed");
            }
        });
        
        thread.setName(threadName);
        return thread;
    }
    
    /**
     * Method demonstrating join() and synchronization
     */
    public void runTasksWithJoin(Runnable... tasks) throws InterruptedException {
        Thread[] threads = new Thread[tasks.length];
        
        // Create and start threads
        for (int i = 0; i < tasks.length; i++) {
            threads[i] = createCustomThread(tasks[i], "JoinThread-" + i);
            threads[i].start();
        }
        
        // Wait for all threads to complete using join()
        for (Thread thread : threads) {
            thread.join(); // Wait for this thread to complete
        }
        
        System.out.println("All threads completed successfully");
    }
    
    /**
     * Method demonstrating synchronized block
     */
    public void processWithSynchronization(Runnable criticalSection) {
        synchronized (this) {
            System.out.println("Entered synchronized block in thread: " + Thread.currentThread().getName());
            criticalSection.run();
            System.out.println("Exiting synchronized block in thread: " + Thread.currentThread().getName());
        }
    }
    
    /**
     * Method demonstrating wait/notify pattern
     */
    public void demonstrateWaitNotify() {
        final Object lock = new Object();
        
        Thread waiter = new Thread(() -> {
            synchronized (lock) {
                try {
                    System.out.println("Waiter thread waiting...");
                    lock.wait(); // Wait for notification
                    System.out.println("Waiter thread notified and resumed");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        
        Thread notifier = new Thread(() -> {
            synchronized (lock) {
                try {
                    Thread.sleep(1000); // Simulate work
                    System.out.println("Notifier thread sending notification");
                    lock.notify(); // Notify waiting thread
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        
        waiter.start();
        notifier.start();
    }
    
    /**
     * Method demonstrating atomic operations
     */
    public void demonstrateAtomicOperations() {
        Runnable incrementTask = () -> {
            for (int i = 0; i < 1000; i++) {
                taskCounter.incrementAndGet(); // Atomic operation
            }
        };
        
        Thread thread1 = new Thread(incrementTask);
        Thread thread2 = new Thread(incrementTask);
        
        thread1.start();
        thread2.start();
        
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Final counter value: " + taskCounter.get());
    }
    
    /**
     * Method demonstrating thread interruption
     */
    public void demonstrateInterruption() {
        Thread longRunningThread = new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    System.out.println("Working... " + i);
                    Thread.sleep(500);
                    
                    // Check for interruption
                    if (Thread.currentThread().isInterrupted()) {
                        System.out.println("Thread was interrupted, cleaning up...");
                        break;
                    }
                }
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted during sleep");
                Thread.currentThread().interrupt();
            }
        });
        
        longRunningThread.start();
        
        // Interrupt after 2 seconds
        try {
            Thread.sleep(2000);
            longRunningThread.interrupt();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    /**
     * Shutdown method
     */
    public void shutdown() {
        isRunning = false;
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(5, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
    
    public boolean isRunning() {
        return isRunning;
    }
}
