package app;

import javafx.application.Application;
import javafx.stage.Stage;
import view.Dashboard;

public class MainApp extends Application {
    
    @Override
    public void start(Stage stage) {
        Dashboard dashboard = new Dashboard();
        dashboard.show(stage);
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}