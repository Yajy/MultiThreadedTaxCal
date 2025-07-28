package org.example.dao;

import org.example.model.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class ItemDao {
    private static final Logger logger = LoggerFactory.getLogger(ItemDao.class);
    private static String url;
    private static String user;
    private static String password;

    static {
        try (InputStream input = ItemDao.class.getClassLoader().getResourceAsStream("config.properties")) {
            Properties prop = new Properties();
            if (input == null) {
                throw new RuntimeException("config.properties not found");
            }
            prop.load(input);
            url = prop.getProperty("db.url");
            user = prop.getProperty("db.user");
            password = prop.getProperty("db.password");
        } catch (Exception e) {
            logger.error("Failed to load DB config", e);
            throw new ExceptionInInitializerError(e);
        }
    }

    public List<Item> loadItems() {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT name, price, quantity, type FROM items";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            logger.info("Connected to database, fetching items...");
            while (rs.next()) {
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                int quantity = rs.getInt("quantity");
                String type = rs.getString("type");
                items.add(new Item(name, price, quantity, type));
            }
            logger.info("Fetched {} items from database.", items.size());
        } catch (SQLException e) {
            logger.error("Error loading items from database", e);
        }

        return items;
    }
}
