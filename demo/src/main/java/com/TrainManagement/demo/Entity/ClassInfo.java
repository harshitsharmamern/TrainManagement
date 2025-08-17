package com.TrainManagement.demo.Entity;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class ClassInfo {
    private int seatsAvailable;
    private double price;
}