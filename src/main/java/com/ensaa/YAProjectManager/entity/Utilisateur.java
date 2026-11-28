package com.ensaa.YAProjectManager.entity;

import com.ensaa.YAProjectManager.entity.enums.UserRole;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
@Entity
public class Utilisateur {


    @Id
    private long id;

    private String username;
    private String email;
    private String password;
    private UserRole role;

}
