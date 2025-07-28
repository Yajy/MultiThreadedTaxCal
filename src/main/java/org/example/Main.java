package org.example;

import org.example.dao.ItemDao;
import org.example.model.Item;
import org.example.task.ItemProcessorTask;
import org.example.task.ItemReaderTask;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Starting application...");

        BlockingQueue<Item> queue = new LinkedBlockingQueue<>(10); // capacity can be tuned
        List<Item> processedItems = new ArrayList<>();

        ItemDao itemDao = new ItemDao();
        ItemReaderTask producer = new ItemReaderTask(queue, itemDao);
        ItemProcessorTask consumer = new ItemProcessorTask(queue, processedItems);

        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            // Submit tasks
            executor.submit(producer);

            // Delaying the start of consumer slightly so producer fills queue first
            Thread.sleep(500);

            executor.submit(consumer);


            Thread.sleep(5000);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.error("Main thread interrupted", e);
        } finally {
            executor.shutdownNow(); // try to stop threads
            logger.info("Executor service shutdown initiated.");
        }


        logger.info("=== Processed Items ===");
        for (Item item : processedItems) {
            System.out.printf("Name: %s | Price: %.2f | Quantity: %d | Type: %s | Tax: %.2f | Final Price: %.2f%n",
                    item.getName(), item.getPrice(), item.getQuantity(), item.getType(),
                    item.getTax(), item.getFinalPrice());
        }

        logger.info("Application finished.");
    }
}
