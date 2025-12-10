module com.yuosef.demo1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.mongodb.driver.sync.client;
    requires org.mongodb.bson;
    requires org.mongodb.driver.core;
    requires javafx.graphics;
    requires java.rmi;
    requires static lombok;


    opens com.yuosef.demo1 to javafx.fxml;
    exports com.yuosef.demo1;
    exports com.yuosef.demo1.Controllers;
    opens com.yuosef.demo1.Controllers to javafx.fxml;
    exports com.yuosef.demo1.MongoConfig;
    opens com.yuosef.demo1.MongoConfig to javafx.fxml;
}