package controller;

import model.Item;
import model.FileStorage;
import java.util.List;

public class ItemController {
    private FileStorage storage;
    
    public ItemController() {
        storage = new FileStorage();
    }
    
    // Report a lost item
    public String reportLost(String brand, String color, String location) {
        if (brand.isEmpty() || color.isEmpty() || location.isEmpty()) {
            return "Please fill in all fields!";
        }
        
        Item item = new Item(brand, color, location, "LOST");
        storage.saveItem(item);
        return "✅ Lost item reported: " + brand + " (" + color + ")";
    }
    
    // Get all items
    public List<Item> getAllItems() {
        return storage.getAllItems();
    }
    
    // Get lost items only
    public List<Item> getLostItems() {
        return storage.getLostItems();
    }
    
    // Get found items only
    public List<Item> getFoundItems() {
        return storage.getFoundItems();
    }
    
    // Search items
    public List<Item> searchItems(String keyword) {
        return storage.searchItems(keyword);
    }
    
    // Mark item as found
    public String markAsFound(int itemId) {
        boolean success = storage.markAsFound(itemId);
        return success ? "✅ Item #" + itemId + " marked as FOUND!" : 
                         "❌ Item not found!";
    }
    
    // Delete item
    public String deleteItem(int itemId) {
        boolean success = storage.deleteItem(itemId);
        return success ? "✅ Item #" + itemId + " deleted!" : 
                         "❌ Item not found!";
    }
}