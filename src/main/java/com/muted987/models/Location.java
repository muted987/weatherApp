package com.muted987.models;


import lombok.Data;

import jakarta.persistence.*;

@Entity
@Data
@Table(name="locations", schema="weatherapp")
public class Location {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long id;
    private String name;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userid")
    private User user;
    private Double latitude;
    private Double longitude;

}
