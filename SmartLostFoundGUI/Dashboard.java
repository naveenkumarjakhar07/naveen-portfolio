package view;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Dashboard {

    public void show(Stage stage){

        TextField nameField = new TextField();
        nameField.setPromptText("Item Name");

        TextField locationField = new TextField();
        locationField.setPromptText("Location");

        Button submit = new Button("Report Lost");

        Label result = new Label();

        submit.setOnAction(e ->
            result.setText("Item reported: " + nameField.getText())
        );

        VBox root = new VBox(10, nameField, locationField, submit, result);

        Scene scene = new Scene(root, 400, 300);

        stage.setTitle("Smart Lost & Found");
        stage.setScene(scene);
        stage.show();
    }
}