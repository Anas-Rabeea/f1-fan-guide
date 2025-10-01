package com.f1.f1_project.api.entity.racedata;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "race_data")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RaceData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer raceId;

    @Column(name = "type", nullable = false)
    private String type;

    @Column(name = "position_display_order", nullable = false)
    private Integer positionDisplayOrder;

    @Column(name = "position_number")
    private Integer positionNumber;

    @Column(name = "position_text", nullable = false)
    private String positionText;

    @Column(name = "driver_number", nullable = false)
    private String driverNumber;

    @Column(name = "driver_id", nullable = false)
    private String driverId;

    @Column(name = "constructor_id", nullable = false)
    private String constructorId;

    @Column(name = "engine_manufacturer_id", nullable = false)
    private String engineManufacturerId;

    @Column(name = "tyre_manufacturer_id", nullable = false)
    private String tyreManufacturerId;

    @Column(name = "race_points")
    private BigDecimal racePoints;

    @Column(name = "race_laps")
    private Integer raceLaps;

    @Column(name = "race_time")
    private String raceTime;

    @Column(name = "race_time_millis")
    private Integer raceTimeMillis;

    @Column(name = "race_gap")
    private String raceGap;

    @Column(name = "race_interval")
    private String raceInterval;

    @Column(name = "race_reason_retired")
    private String raceReasonRetired;

}
