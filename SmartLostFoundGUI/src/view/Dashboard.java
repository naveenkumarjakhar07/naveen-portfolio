package view;

import controller.ItemController;
import model.Item;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.List;

public class Dashboard {
    private ItemController controller;
    private ListView<String> itemListView;
    private TextField brandField, colorField, locationField, searchField;
    private Label statusLabel;
    private ObservableList<String> displayList;
    
    public Dashboard() {
        controller = new ItemController();
        displayList = FXCollections.observableArrayList();
    }
    
    public void show(Stage stage) {
        // Create main layout
        VBox mainLayout = new VBox(10);
        mainLayout.setPadding(new Insets(10));
        
        // Title
        Label title = new Label("🎧 Smart Lost & Found System");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        // Input Section
        TitledPane inputPane = createInputPane();
        
        // Search Section
        TitledPane searchPane = createSearchPane();
        
        // Items Display Section
        TitledPane listPane = createListPane();
        
        // Action Buttons Section
        HBox actionButtons = createActionButtons();
        
        // Status Label
        statusLabel = new Label("Ready");
        statusLabel.setStyle("-fx-padding: 10; -fx-background-color: #f0f0f0;");
        
        // Add all sections
        mainLayout.getChildren().addAll(
            title, 
            inputPane, 
            searchPane, 
            listPane,
            actionButtons,
            statusLabel
        );
        
        // Load initial data
        refreshItemList();
        
        // Setup scene
        Scene scene = new Scene(mainLayout, 600, 700);
        stage.setTitle("Smart Lost & Found System");
        stage.setScene(scene);
        stage.show();
    }
    
    private TitledPane createInputPane() {
        GridPane inputGrid = new GridPane();
        inputGrid.setHgap(10);
        inputGrid.setVgap(10);
        inputGrid.setPadding(new Insets(10));
        
        // Create input fields
        brandField = new TextField();
        brandField.setPromptText("Enter brand (e.g., Apple)");
        
        colorField = new TextField();
        colorField.setPromptText("Enter color (e.g., White)");
        
        locationField = new TextField();
        locationField.setPromptText("Enter location (e.g., Library)");
        
        Button reportBtn = new Button("📝 Report Lost Item");
        reportBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        reportBtn.setOnAction(e -> reportLost());
        
        // Add to grid
        inputGrid.addRow(0, new Label("Brand:"), brandField);
        inputGrid.addRow(1, new Label("Color:"), colorField);
        inputGrid.addRow(2, new Label("Location:"), locationField);
        inputGrid.add(reportBtn, 0, 3, 2, 1);
        
        return new TitledPane("📌 Report Lost Item", inputGrid);
    }
    
    private TitledPane createSearchPane() {
        HBox searchBox = new HBox(10);
        searchBox.setPadding(new Insets(10));
        
        searchField = new TextField();
        searchField.setPromptText("Search by brand, color, or location...");
        searchField.setPrefWidth(300);
        
        Button searchBtn = new Button("🔍 Search");
        searchBtn.setOnAction(e -> searchItems());
        
        Button clearBtn = new Button("Clear");
        clearBtn.setOnAction(e -> {
            searchField.clear();
            refreshItemList();
        });
        
        searchBox.getChildren().addAll(searchField, searchBtn, clearBtn);
        return new TitledPane("🔎 Search Items", searchBox);
    }
    
    private TitledPane createListPane() {
        VBox listBox = new VBox(10);
        listBox.setPadding(new Insets(10));
        
        // Create ListView
        itemListView = new ListView<>(displayList);
        itemListView.setPrefHeight(200);
        
        // Filter buttons
        HBox filterButtons = new HBox(10);
        Button allBtn = new Button("All Items");
        allBtn.setOnAction(e -> refreshItemList());
        
        Button lostBtn = new Button("Lost Items");
        lostBtn.setOnAction(e -> showLostItems());
        
        Button foundBtn = new Button("Found Items");
        foundBtn.setOnAction(e -> showFoundItems());
        
        filterButtons.getChildren().addAll(allBtn, lostBtn, foundBtn);
        
        listBox.getChildren().addAll(filterButtons, itemListView);
        return new TitledPane("📋 Items List", listBox);
    }
    
    private HBox createActionButtons() {
        HBox buttonBox = new HBox(10);
        buttonBox.setPadding(new Insets(10));
        buttonBox.setStyle("-fx-alignment: center;");
        
        Button markFoundBtn = new Button("✅ Mark Selected as Found");
        markFoundBtn.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
        markFoundBtn.setOnAction(e -> markSelectedAsFound());
        
        Button deleteBtn = new Button("🗑️ Delete Selected");
        deleteBtn.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");
        deleteBtn.setOnAction(e -> deleteSelected());
        
        Button refreshBtn = new Button("🔄 Refresh");
        refreshBtn.setOnAction(e -> refreshItemList());
        
        buttonBox.getChildren().addAll(markFoundBtn, deleteBtn, refreshBtn);
        return buttonBox;
    }
    
    private void reportLost() {
        String result = controller.reportLost(
            brandField.getText(),
            colorField.getText(),
            locationField.getText()
        );
        
        statusLabel.setText(result);
        
        if (!result.contains("fill in all fields")) {
            // Clear fields
            brandField.clear();
            colorField.clear();
            locationField.clear();
            refreshItemList();
        }
    }
    
    private void searchItems() {
        String keyword = searchField.getText();
        if (keyword.isEmpty()) {
            refreshItemList();
            return;
        }
        
        List<Item> results = controller.searchItems(keyword);
        updateDisplayList(results);
        statusLabel.setText("Found " + results.size() + " items matching '" + keyword + "'");
    }
    
    private void refreshItemList() {
        List<Item> items = controller.getAllItems();
        updateDisplayList(items);
        statusLabel.setText("Showing all " + items.size() + " items");
    }
    
    private void showLostItems() {
        List<Item> items = controller.getLostItems();
        updateDisplayList(items);
        statusLabel.setText("Showing " + items.size() + " lost items");
    }
    
    private void showFoundItems() {
        List<Item> items = controller.getFoundItems();
        updateDisplayList(items);
        statusLabel.setText("Showing " + items.size() + " found items");
    }
    
    private void updateDisplayList(List<Item> items) {
        displayList.clear();
        for (Item item : items) {
            displayList.add(item.toString());
        }
    }
    
    private void markSelectedAsFound() {
        String selected = itemListView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setText("Please select an item first!");
            return;
        }
        
        // Extract ID from the string
        int id = extractIdFromString(selected);
        if (id > 0) {
            String result = controller.markAsFound(id);
            statusLabel.setText(result);
            refreshItemList();
        }
    }
    
    private void deleteSelected() {
        String selected = itemListView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setText("Please select an item first!");
            return;
        }
        
        int id = extractIdFromString(selected);
        if (id > 0) {
            String result = controller.deleteItem(id);
            statusLabel.setText(result);
            refreshItemList();
        }
    }
    
    private int extractIdFromString(String itemString) {
        try {
            // Format: [ID: 1] Apple White...
            int start = itemString.indexOf("[ID: ") + 5;
            int end = itemString.indexOf("]");
            return Integer.parseInt(itemString.substring(start, end));
        } catch (Exception e) {
            return -1;
        }
    }
}