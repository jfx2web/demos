package hello;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloButton extends Application {
    public static void main(String[] args) { launch(args); }

    @Override
    public void start(Stage stage) {
        var button = new Button("Say 'Hello World'");
        var label = new Label();
        button.setOnAction(e -> label.setText("Hello World!"));
        stage.setScene(new Scene(new VBox(10, button, label), 300, 100));
        stage.show();
    }
}
