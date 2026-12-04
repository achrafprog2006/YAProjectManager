package com.ensaa.YAProjectManager.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
@Entity
@Table(name = "epic")
public class Epic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String titre;
    private String description;

    private boolean isDefault;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_backlog_id")
    private ProductBacklog productBacklog;

    // garde le nom "isDefault" dans le JSON (non modifiable par le client)
    @JsonProperty(value = "isDefault", access = JsonProperty.Access.READ_ONLY)
    public boolean isDefault() {
        return isDefault;
    }
}
