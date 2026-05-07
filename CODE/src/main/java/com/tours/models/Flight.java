package com.tours.models;

import lombok.*;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
@Data
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private int fare;
    private String fName;
    private String fromCity;
    private String toCity;
    private String fromState;
    private String fromCountry;
    private String toState;
    private String toCountry;

}
