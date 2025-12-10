package com.yuosef.demo1;

import com.yuosef.demo1.Controllers.HelloController;
import com.yuosef.demo1.MongoConfig.MongoExample;
import com.yuosef.demo1.MongoConfig.MongoService;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    private MongoService mongoService;
    private MongoExample mongoExample;

    @Override
    public void start(Stage stage) throws IOException {

            String uri = "mongodb://admin:secret@localhost:27017/?authSource=admin";
            mongoService = new MongoService(uri, "User");
            mongoExample = new MongoExample(mongoService);

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Login.fxml"));
        Parent root = fxmlLoader.load();                // <<< load first

        Scene scene = new Scene(root);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) {
        launch();
    }
}