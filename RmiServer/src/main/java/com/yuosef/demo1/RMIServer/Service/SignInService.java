package com.yuosef.demo1.RMIServer.Service;

import Rmi.SignIn;
import Rmi.UserDto;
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
    public UserDto logIn(String name, String password) throws  Exception{
        String uri = "mongodb+srv://jamalyuosef0:VUsokHVOALMsR7P7@yuosef33.vrj7ekp.mongodb.net/?appName=yuosef33";
        mongoService = new MongoService(uri, "Egovernment");
        mongoExample = new MongoExample(mongoService);
        ServerUser serveruser = mongoExample.getUsernByname(name);
        if (serveruser == null) {
            return null;
        }
        if (!serveruser.getPassword().equals(password)) {
            return null;
        }
        UserDto user = new UserDto();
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
        String uri = "mongodb+srv://jamalyuosef0:VUsokHVOALMsR7P7@yuosef33.vrj7ekp.mongodb.net/?appName=yuosef33";
        mongoService = new MongoService(uri, "Egovernment");
        mongoExample = new MongoExample(mongoService);
        mongoExample.insertPerson(name, age, password, UserRole.CITIZEN);
        mongoService.close();
        return true;
    }


}
