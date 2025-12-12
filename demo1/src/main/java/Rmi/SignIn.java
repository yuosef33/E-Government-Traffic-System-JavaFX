package Rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface SignIn extends Remote {
    UserDto logIn(String name, String password) throws RemoteException;
    boolean register(String name, String password, Integer age) throws  Exception;

}
