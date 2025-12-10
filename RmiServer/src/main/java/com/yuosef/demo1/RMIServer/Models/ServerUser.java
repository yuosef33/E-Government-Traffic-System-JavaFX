package com.yuosef.demo1.RMIServer.Models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ServerUser {
    private String id;
    private String name;
    private int age;
    private String password;
    private UserRole role;
}
