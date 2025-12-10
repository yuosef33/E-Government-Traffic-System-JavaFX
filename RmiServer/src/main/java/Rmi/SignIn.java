package Rmi;

import java.rmi.Remote;


public interface SignIn extends Remote {
    User logIn(String name, String password) throws  Exception;
    boolean register(String name, String password, Integer age) throws  Exception;
}
