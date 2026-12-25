package people;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

/** An ordinary JavaFX app. Nothing in it knows of the web; pom.xml decides where it runs. */
public class People extends Application {
    public static void main(String[] args) { launch(args); }

    @Override
    public void start(Stage stage) {
        var people = FXCollections.observableArrayList("Ada", "Alan", "Barbara", "Dennis", "Edsger", "Frances", "James", "Radia");
        var search = new TextField();
        search.setPromptText("Search");
        var found = new FilteredList<>(people);
        search.textProperty().addListener((o, was, now) -> found.setPredicate(name -> name.toLowerCase().contains(now.toLowerCase())));
        var table = new TableView<>(found);
        var column = new TableColumn<String, String>("Name");
        column.setCellValueFactory(row -> new SimpleStringProperty(row.getValue()));
        column.setPrefWidth(200);
        table.getColumns().add(column);

        var name = new TextField();
        name.setPromptText("New name");
        var add = new Button("Add");
        add.setDefaultButton(true);
        add.disableProperty().bind(name.textProperty().isEmpty());
        add.setOnAction(e -> {
            people.add(name.getText());
            name.clear();
        });
        var count = new Label();
        count.textProperty().bind(javafx.beans.binding.Bindings.size(found).asString("%d people"));

        var form = new HBox(8, name, add, count);
        form.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        var root = new VBox(8, search, table, form);
        root.setPadding(new Insets(12));
        VBox.setVgrow(table, Priority.ALWAYS);
        stage.setTitle("People");
        stage.setScene(new Scene(root, 420, 360));
        stage.show();
    }
}
