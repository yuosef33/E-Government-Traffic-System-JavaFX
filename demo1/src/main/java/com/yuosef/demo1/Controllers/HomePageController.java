package com.yuosef.demo1.Controllers;

import Rmi.User;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HomePageController {
    @FXML
    private Label welcomeLabel;
    private User currentUser;

    public void currentUser(User currentUser) {
       this.currentUser = currentUser;
        welcomeLabel.setText("Welcome " + currentUser.getRole() +" "+currentUser.getName());

    }

}
