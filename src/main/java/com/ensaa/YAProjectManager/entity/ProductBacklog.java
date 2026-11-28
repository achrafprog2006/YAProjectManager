package com.ensaa.YAProjectManager.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
@Entity
public class ProductBacklog {


    @Id
    private long id;
    private String nom;
    private String description;
    private LocalDate dateCreation;
}
