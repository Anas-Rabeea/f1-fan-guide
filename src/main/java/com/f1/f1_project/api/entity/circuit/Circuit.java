package com.f1.f1_project.api.entity.circuit;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "circuit")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Circuit {

    @Id
    @Column(name = "id", length = 100)
    private String id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "location")
    private String location;

    @Column(name = "country_id", nullable = false)
    private String countryId;

    @Column(name = "length")
    private Double length;

    @Column(name = "turns")
    private Integer turns;

    @Column(name = "direction")
    private String direction;

    // Getters and Setters
}
