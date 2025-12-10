package com.yuosef.demo1.Controllers;

import Rmi.SignIn;
import Rmi.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.rmi.Naming;

public class RegisterController {
    @FXML
    private TextField nameField;
    @FXML
    private TextField ageField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Button btnRegister;
    @FXML
    private Label errorLabel;

    public void onSave(){
        String name = nameField.getText();
        String password = passwordField.getText();
        Integer age;
     if(name.isEmpty() || password.isEmpty() || ageField.getText().isEmpty()){
         errorLabel.setText("Please fill all fields");
         return;
     }
     try {
         age = Integer.parseInt(ageField.getText());
     } catch (NumberFormatException e) {
         errorLabel.setText("Age must be a number");
         return;
     }

     try {
        SignIn signIn = (SignIn) Naming.lookup("rmi://localhost/signIn");
      boolean result= signIn.register(name, password, age);
      if(result){
          errorLabel.setText("");
          goToLoginForm();
      }
      else {
          errorLabel.setText("Unknown error happened");
      }
     } catch (Exception e) {
         e.printStackTrace();
     }
    }

    public void backToLogin(){
        goToLoginForm();
    }
    private void goToLoginForm() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/yuosef/demo1/Login.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            Stage stage = (Stage) btnRegister.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
