package com.yuosef.demo1.Controllers;

import Rmi.UserDto;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class CitizenHomePageController {
    @FXML
    private Label welcomeLabel;
    @FXML
    private Button applyLicenseBtn;
    @FXML
    private Button submitComplaintBtn;
    @FXML
    private Button viewFinesBtn;
    @FXML
    private Button updateDataBtn;
    @FXML
    private Button logOutBtn;

    private UserDto currentUser;

    public void currentUser(UserDto currentUser) {       /// this function runs on homepage startup
       this.currentUser = currentUser;
        welcomeLabel.setText("Welcome " + currentUser.getRole() +" "+currentUser.getName());
    }

    public void applyLicense() {}
    public void submitComplaint() {}
    public void viewFines() {}
    public void updateData() {}

    public void logOut() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/yuosef/demo1/Login.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) logOutBtn.getScene().getWindow();
        stage.setScene(scene);
    }


}
