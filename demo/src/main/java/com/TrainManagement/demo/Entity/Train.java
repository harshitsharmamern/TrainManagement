package com.TrainManagement.demo.Entity;

import java.util.List;
import java.util.Map;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapKeyColumn;
import lombok.Data;

@Entity
@Data
public class Train {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String trainNumber;
    private String trainName;
    private String origin;
    private String destination;
    private String originStation;
    private String destinationStation;
    private String departureTime;
    private String arrivalTime;
    private String date;
    private String status;

    @ElementCollection
    @CollectionTable(name = "train_classes", joinColumns = @JoinColumn(name = "train_id"))
    @MapKeyColumn(name = "class_type")
    private Map<String, ClassInfo> classes;

    // amenities (list of strings)
    @ElementCollection
    private List<String> amenities;
}

