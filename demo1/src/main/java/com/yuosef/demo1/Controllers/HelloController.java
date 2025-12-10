package com.yuosef.demo1.Controllers;

import com.yuosef.demo1.Models.UserRole;
import com.yuosef.demo1.MongoConfig.MongoExample;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.bson.Document;

public class HelloController {

    @FXML
    private Button btnAddUser;
    @FXML
    private TextField nameField;
    @FXML
    private TextField ageField;
    @FXML
    private Label errorLabel;

    private MongoExample mongoExample;

    public void setMongoExample(MongoExample mongoExample){
        this.mongoExample = mongoExample;
    }


    @FXML
    public void addtodb(){
        if (mongoExample == null) {
            System.out.println("Database not initialized");
            return;
        }

        String name = nameField.getText().trim();
        String ageText = ageField.getText().trim();

        if (name.isEmpty() || ageText.isEmpty()) {
            errorLabel.setText("Please enter both name and age.");
            return;    // stop execution
        }
        int age;
        try {
            age = Integer.parseInt(ageText);
        } catch (NumberFormatException ex) {
            errorLabel.setText("Age must be a number.");
            return;
        }
        Task<Void> task = new Task<>() {
            @Override
            protected Void call() {
                try {

                    mongoExample.insertPerson(name, age,"12345", UserRole.Citizen);
                    String all = mongoExample.fetchPeople();
                    System.out.println("++ user entered -------");
                    System.out.println(all);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                return null;
            }

            @Override
            protected void succeeded() {
                goToHomeForm(name);
            }

            @Override
            protected void failed() {
                Platform.runLater(() -> errorLabel.setText("Insert failed."));
            }
        };

        Task<Void> checker=new Task<>() {
            @Override
            protected Void call() {
                try {
                   Document document= mongoExample.getPersonByname(name);
                   if(document==null){
                       Platform.runLater(() -> errorLabel.setText("User not found."));
                   }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                return null;
            }
            @Override
            protected void succeeded() {
                new Thread(task).start();
            }
        };

        new Thread(checker).start();



    }

    private void goToHomeForm(String name) {

    }
}