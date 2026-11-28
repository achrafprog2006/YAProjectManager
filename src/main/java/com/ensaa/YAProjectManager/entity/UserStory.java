package com.ensaa.YAProjectManager.entity;

import com.ensaa.YAProjectManager.entity.enums.Priorite;
import com.ensaa.YAProjectManager.entity.enums.Statut;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
@Entity
public class UserStory {


    @Id
    private long id;

    private String titre;
    private String description ;
    private Priorite priorite;
    private Statut statut;
    private LocalDate dateCreation ;


}
