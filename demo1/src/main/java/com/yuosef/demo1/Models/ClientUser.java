package com.yuosef.demo1.Models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientUser {
    private String id;
    private String name;
    private String password;
    private UserRole role;

}
