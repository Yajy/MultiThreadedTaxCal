package org.example.task;


import org.example.dao.ItemDao;
import org.example.model.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.concurrent.BlockingQueue;

public class ItemReaderTask implements Runnable {
    private static final Logger logger = LoggerFactory.getLogger(ItemReaderTask.class);
    private final BlockingQueue<Item> queue;
    private final ItemDao itemDao;

    public ItemReaderTask(BlockingQueue<Item> queue, ItemDao itemDao) {
        this.queue = queue;
        this.itemDao = itemDao;
    }

    @Override
    public void run() {
        try {
            logger.info("Starting to read items from database...");
            List<Item> items = itemDao.loadItems();
            for (Item item : items) {
                queue.put(item); // blocking if queue is full
                logger.info("Produced: {}", item);
            }
            logger.info("All items read and added to queue.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.error("Producer thread interrupted", e);
        }
    }
}
