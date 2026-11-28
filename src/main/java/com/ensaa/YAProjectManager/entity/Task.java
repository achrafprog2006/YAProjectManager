package com.ensaa.YAProjectManager.entity;

import com.ensaa.YAProjectManager.entity.enums.Statut;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
public class Task {



    @Id
    private long id;
    private String titre;
    private String description;
    private Statut statut;

}
