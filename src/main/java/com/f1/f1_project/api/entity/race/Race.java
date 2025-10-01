package com.f1.f1_project.api.entity.race;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "race")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Race {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "year", nullable = false)
    private Integer year;

    @Column(name = "round", nullable = false)
    private Integer round;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "time")
    private String time;

    @Column(name = "grand_prix_id", nullable = false)
    private String grandPrixId;

    @Column(name = "official_name", nullable = false)
    private String officialName;

    @Column(name = "circuit_id", nullable = false)
    private String circuitId;

    @Column(name = "laps")
    private Integer laps;

    @Column(name = "distance", precision = 6, scale = 3)
    private BigDecimal distance;

}
