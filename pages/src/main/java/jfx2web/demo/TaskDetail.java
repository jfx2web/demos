package jfx2web.demo;

import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import javafx.collections.FXCollections;
import jfx2web.*;

/** The selected task, editable: its fields are bound both ways to the task, rebound when another task is shown. */
final class TaskDetail extends VBox {
    final TextField title = new TextField();
    final CheckBox done = new CheckBox("Done");
    final ChoiceBox<String> priority = new ChoiceBox<>(FXCollections.observableArrayList("Low", "Normal", "High"));
    final TextArea notes = new TextArea();
    Task shown;

    TaskDetail() {
        super(6);
        getStyleClass().add("detail");
        notes.setPromptText("Notes");
        notes.setPrefRowCount(5);
        getChildren().addAll(new Label("Title"), title, done, new Label("Priority"), priority, new Label("Notes"), notes);
    }

    void show(Task task) {
        if (shown != null) {
            title.textProperty().unbindBidirectional(shown.titleProperty());
            done.selectedProperty().unbindBidirectional(shown.doneProperty());
            priority.valueProperty().unbindBidirectional(shown.priorityProperty());
            notes.textProperty().unbindBidirectional(shown.notesProperty());
        }
        shown = task;
        if (task == null) return;
        title.textProperty().bindBidirectional(task.titleProperty());
        done.selectedProperty().bindBidirectional(task.doneProperty());
        priority.valueProperty().bindBidirectional(task.priorityProperty());
        notes.textProperty().bindBidirectional(task.notesProperty());
    }
}
