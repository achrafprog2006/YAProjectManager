package com.ensaa.YAProjectManager.entity;

import com.ensaa.YAProjectManager.entity.enums.StatutSprint;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
@Entity
public class SprintBacklog {

    @Id
    private long id;
    private String nom;
    private String objectif;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutSprint statut;

}
