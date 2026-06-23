package com.login.r2dbc.entities;

import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class UsersEntity {

    @Id
    private Long id;
    private String firstName;
    private String secondName;
    private String lastName;
    private String secondLastName;
    private String email;
    private String username;
    private String password;

}
