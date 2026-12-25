package themes;

import atlantafx.base.theme.*;
import java.util.List;
import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

/** JavaFX's controls in the themes of AtlantaFX. An ordinary JavaFX app; pom.xml decides where it runs. */
public class Themes extends Application {
    private static final List<Theme> ALL = List.of(new PrimerLight(), new PrimerDark(), new NordLight(), new NordDark(), new CupertinoLight(), new CupertinoDark(), new Dracula());
    private static String first = "";

    public static void main(String[] args) {
        if (args.length > 0) first = args[0];
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        var choice = new ChoiceBox<String>();
        for (var theme : ALL) choice.getItems().add(theme.getName());
        choice.valueProperty().addListener((o, was, now) -> ALL.stream().filter(t -> t.getName().equals(now)).forEach(t -> Application.setUserAgentStylesheet(t.getUserAgentStylesheet())));
        choice.setValue(choice.getItems().contains(first) ? first : ALL.get(0).getName());

        var top = row(new Label("Theme"), choice);
        var tabs = new TabPane(tab("Controls", controls()), tab("Table", table()), tab("Tree and list", new HBox(12, wide(tree()), wide(list()))));
        VBox.setVgrow(tabs, Priority.ALWAYS);
        var root = new VBox(12, top, tabs);
        root.setPadding(new Insets(16));
        stage.setTitle("AtlantaFX in the browser");
        stage.setScene(new Scene(root, 640, 560));
        stage.show();
    }

    private static Node wide(Node node) {
        HBox.setHgrow(node, Priority.ALWAYS);
        return node;
    }

    private static Tab tab(String name, Node content) {
        var tab = new Tab(name, content);
        tab.setClosable(false);
        return tab;
    }

    private static Node controls() {
        var ok = new Button("Default");
        ok.setDefaultButton(true);
        var off = new Button("Disabled");
        off.setDisable(true);
        var on = new ToggleButton("Toggle");
        on.setSelected(true);
        var check = new CheckBox("Check me");
        check.setSelected(true);
        var some = new CheckBox("Some of them");
        some.setIndeterminate(true);
        var group = new ToggleGroup();
        RadioButton small = new RadioButton("Small"), large = new RadioButton("Large");
        small.setToggleGroup(group);
        large.setToggleGroup(group);
        small.setSelected(true);
        var name = new TextField();
        name.setPromptText("Your name");
        var colours = new ComboBox<>(FXCollections.observableArrayList("Red", "Green", "Blue"));
        colours.setValue("Green");
        var slider = new Slider(0, 100, 40);
        var bar = new ProgressBar();
        bar.progressProperty().bind(slider.valueProperty().divide(100));
        var round = new ProgressIndicator();
        round.progressProperty().bind(bar.progressProperty());
        var text = new TextArea("Several lines\nof text");
        text.setPrefRowCount(3);
        var all = new VBox(14, row(ok, new Button("Button"), off, on, new Hyperlink("A link")),
            row(styled("Accent", Styles.ACCENT), styled("Success", Styles.SUCCESS), styled("Danger", Styles.DANGER), styled("Outlined", Styles.BUTTON_OUTLINED, Styles.ACCENT), styled("Flat", Styles.FLAT)),
            row(check, some, small, large), row(name, colours, new Spinner<Integer>(0, 100, 5)), row(slider, bar, round), text,
            new TitledPane("A titled pane", new Label("Its content")));
        all.setPadding(new Insets(14, 2, 2, 2));
        return all;
    }

    private static Button styled(String text, String... classes) {
        var button = new Button(text);
        button.getStyleClass().addAll(classes);
        return button;
    }

    private static HBox row(Node... nodes) {
        var row = new HBox(10, nodes);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    private static Node table() {
        var table = new TableView<>(FXCollections.observableArrayList("Mercury,58", "Venus,108", "Earth,150", "Mars,228", "Jupiter,778", "Saturn,1427", "Uranus,2871", "Neptune,4498"));
        for (var i = 0; i < 2; i++) {
            var at = i;
            var column = new TableColumn<String, String>(i == 0 ? "Planet" : "Million km from the sun");
            column.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().split(",")[at]));
            column.setPrefWidth(i == 0 ? 160 : 220);
            table.getColumns().add(column);
        }
        table.getSelectionModel().select(2);
        return table;
    }

    private static Node tree() {
        var root = new TreeItem<>("Animals");
        for (var kind : List.of("Birds,Owl,Swift", "Fish,Carp,Pike")) {
            var parts = kind.split(",");
            var item = new TreeItem<>(parts[0]);
            for (var i = 1; i < parts.length; i++) item.getChildren().add(new TreeItem<>(parts[i]));
            item.setExpanded(parts[0].equals("Birds"));
            root.getChildren().add(item);
        }
        root.setExpanded(true);
        return new TreeView<>(root);
    }

    private static Node list() {
        var list = new ListView<>(FXCollections.observableArrayList("One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten"));
        list.getSelectionModel().select(1);
        return list;
    }
}
