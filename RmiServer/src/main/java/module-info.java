module com.yuosef.demo1.RMIServer {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.rmi;
    requires org.mongodb.driver.sync.client;
    requires java.desktop;
    requires org.mongodb.driver.core;
    requires org.mongodb.bson;
    requires static lombok;



    opens com.yuosef.demo1.RMIServer to javafx.fxml;
    exports com.yuosef.demo1.RMIServer;
    exports com.yuosef.demo1.RMIServer.Models;
    opens com.yuosef.demo1.RMIServer.Models to java.rmi;
    exports Rmi;
    opens Rmi to java.rmi;

}
