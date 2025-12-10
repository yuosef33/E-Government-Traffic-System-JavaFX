package com.yuosef.demo1.Controllers;

import Rmi.SignIn;
import Rmi.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.rmi.Naming;

public class LoginController {
    @FXML
    private TextField userNameField;
    @FXML
    private TextField passwordField;
    @FXML
    private Button btnLogin;
    @FXML
    private Label errorLabel;

    public void login() {
        String name = userNameField.getText();
        String password = passwordField.getText();
        if(name.isEmpty() || password.isEmpty()) {
            System.out.println("Please enter username and password");
            return;
        }
        try {
            SignIn signIn = (SignIn) Naming.lookup("rmi://localhost/signIn");
            User user = signIn.logIn(name, password);
            if (user != null) {
                System.out.println("successfully login");
                System.out.println(user.getId());
                System.out.println(user.getName());
                System.out.println(user.getAge());
                System.out.println(user.getPassword());
                System.out.println(user.getRole());
                System.out.println("--------------------------");
                goToHomeForm(user);
            } else {
                System.out.println("Invalid username or password");
                errorLabel.setText("Invalid username or password");
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void backToRegister(){
        goToRegisterForm();
    }
    private void goToHomeForm(User user) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/yuosef/demo1/HomePage.fxml"));
            Parent root = loader.load();
            HomePageController homePageController=loader.getController();
            homePageController.currentUser(user);
            Scene scene = new Scene(root);
            Stage stage = (Stage) btnLogin.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
       private void goToRegisterForm() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/yuosef/demo1/Register.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            Stage stage = (Stage) btnLogin.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
