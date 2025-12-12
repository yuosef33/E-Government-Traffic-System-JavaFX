package com.yuosef.demo1.RMIServer;

import Rmi.SignIn;
import com.yuosef.demo1.RMIServer.Service.SignInService;
import javafx.application.Application;
import javafx.stage.Stage;
import java.io.IOException;
import java.rmi.AlreadyBoundException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException, AlreadyBoundException {
        // RMI Registry on port 1099
        Registry r =LocateRegistry.createRegistry(1099);
        SignIn signIn = new SignInService();
        r.bind("signIn", signIn);
        System.out.println("The server is ready");
    }
    public static void main(String[] args) {
        launch();
    }
}
