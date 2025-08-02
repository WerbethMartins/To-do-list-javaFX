package com.demo.todolist;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import org.w3c.dom.Text;

public class Controller {
    @FXML
    private TextField taskInput;
    @FXML
    private ListView<String> taskList;

    @FXML
    private Label welcomeText;

    @FXML
    private void addTask() {
        String task = taskInput.getText();
        if (!task.isEmpty()) {
            taskList.getItems().add(task);
            taskInput.clear();
        }
    }

    /* @FXML
        protected void onHelloButtonClick() {
            welcomeText.setText("Welcome to JavaFX Application!");
        }

        <Button onAction="#onHelloButtonClick" text="Hello!" />
    */

}