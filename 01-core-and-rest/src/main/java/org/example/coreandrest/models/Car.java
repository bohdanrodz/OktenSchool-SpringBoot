package org.example.coreandrest.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class Car {
    private int id;
    private String model;
    private String producer;
    private int power;
}
