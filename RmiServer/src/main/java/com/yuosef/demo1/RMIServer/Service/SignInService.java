package com.yuosef.demo1.RMIServer.Service;

import Rmi.SignIn;
import Rmi.User;
import com.yuosef.demo1.RMIServer.Models.ServerUser;
import com.yuosef.demo1.RMIServer.Models.UserRole;
import com.yuosef.demo1.RMIServer.MongoConfig.MongoExample;
import com.yuosef.demo1.RMIServer.MongoConfig.MongoService;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class SignInService extends UnicastRemoteObject implements SignIn {
    private MongoService mongoService;
    private MongoExample mongoExample;

    public SignInService() throws RemoteException {

    }

    @Override
    public User logIn(String name, String password) throws  Exception{
        String uri = "mongodb://admin:secret@localhost:27017/?authSource=admin";
        mongoService = new MongoService(uri, "User");
        mongoExample = new MongoExample(mongoService);
        ServerUser serveruser = mongoExample.getUsernByname(name);
        if (serveruser == null) {
            return null;
        }
        if (!serveruser.getPassword().equals(password)) {
            return null;
        }
        User user = new User();
        user.setId(serveruser.getId());
        user.setName(serveruser.getName());
        user.setAge(serveruser.getAge());
        user.setPassword(serveruser.getPassword());
        user.setRole(serveruser.getRole().toString());

        mongoService.close();
        return user;
    }

    @Override
    public boolean register(String name, String password, Integer age) throws Exception {
        String uri = "mongodb://admin:secret@localhost:27017/?authSource=admin";
        mongoService = new MongoService(uri, "User");
        mongoExample = new MongoExample(mongoService);
        mongoExample.insertPerson(name, age, password, UserRole.Citizen);
        mongoService.close();
        return true;
    }
}
