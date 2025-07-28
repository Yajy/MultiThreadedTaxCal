package org.example.task;

import org.example.model.Item;
import org.example.service.TaxCalculator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.concurrent.BlockingQueue;

public class ItemProcessorTask implements Runnable {
    private static final Logger logger = LoggerFactory.getLogger(ItemProcessorTask.class);
    private final BlockingQueue<Item> queue;
    private final List<Item> processedItems;

    public ItemProcessorTask(BlockingQueue<Item> queue, List<Item> processedItems) {
        this.queue = queue;
        this.processedItems = processedItems;
    }

    @Override
    public void run() {
        try {
            logger.info("Starting to process items...");
            while (true) {
                Item item = queue.take(); // blocking if queue is empty
                double tax = TaxCalculator.calculateTax(item);
                double finalPrice = TaxCalculator.calculateFinalPrice(item);
                item.setTax(tax);
                item.setFinalPrice(finalPrice);

                processedItems.add(item);
                logger.info("Consumed & processed: {}", item);

            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.error("Consumer thread interrupted", e);
        }
    }
}
