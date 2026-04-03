package model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {
    private static final String FILE_NAME = "lostfound.dat";
    private List<Item> items;
    
    public FileStorage() {
        items = new ArrayList<>();
        loadItems();
    }
    
    // Save an item
    public void saveItem(Item item) {
        items.add(item);
        saveToFile();
    }
    
    // Get all items
    public List<Item> getAllItems() {
        return new ArrayList<>(items);
    }
    
    // Get lost items only
    public List<Item> getLostItems() {
        List<Item> lostItems = new ArrayList<>();
        for (Item item : items) {
            if ("LOST".equals(item.getStatus())) {
                lostItems.add(item);
            }
        }
        return lostItems;
    }
    
    // Get found items only
    public List<Item> getFoundItems() {
        List<Item> foundItems = new ArrayList<>();
        for (Item item : items) {
            if ("FOUND".equals(item.getStatus())) {
                foundItems.add(item);
            }
        }
        return foundItems;
    }
    
    // Search items by keyword
    public List<Item> searchItems(String keyword) {
        List<Item> results = new ArrayList<>();
        keyword = keyword.toLowerCase();
        
        for (Item item : items) {
            if (item.getBrand().toLowerCase().contains(keyword) ||
                item.getColor().toLowerCase().contains(keyword) ||
                item.getLocation().toLowerCase().contains(keyword)) {
                results.add(item);
            }
        }
        return results;
    }
    
    // Mark item as found
    public boolean markAsFound(int itemId) {
        for (Item item : items) {
            if (item.getId() == itemId) {
                item.setStatus("FOUND");
                saveToFile();
                return true;
            }
        }
        return false;
    }
    
    // Delete an item
    public boolean deleteItem(int itemId) {
        boolean removed = items.removeIf(item -> item.getId() == itemId);
        if (removed) {
            saveToFile();
        }
        return removed;
    }
    
    // Save to file
    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(FILE_NAME))) {
            oos.writeObject(items);
        } catch (IOException e) {
            System.err.println("Error saving items: " + e.getMessage());
        }
    }
    
    // Load from file
    @SuppressWarnings("unchecked")
    private void loadItems() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(
                    new FileInputStream(file))) {
                items = (List<Item>) ois.readObject();
                // Update id counter to avoid duplicates
                if (!items.isEmpty()) {
                    int maxId = items.stream().mapToInt(Item::getId).max().getAsInt();
                    try {
                        java.lang.reflect.Field idCounterField = Item.class.getDeclaredField("idCounter");
                        idCounterField.setAccessible(true);
                        idCounterField.set(null, maxId + 1);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error loading items: " + e.getMessage());
                items = new ArrayList<>();
            }
        }
    }
}