package com.TrainManagement.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.TrainManagement.demo.Entity.Train;
import com.TrainManagement.demo.service.TrainService;

@RestController
@RequestMapping("/trains")
@CrossOrigin("*")
public class TrainController {

	@Autowired
	private TrainService trainservice ;
	
	@PostMapping("/add")
    public ResponseEntity<Train> addTrain(@RequestBody Train train) {
        return ResponseEntity.ok(trainservice.addTrain(train));
    }
	
	@GetMapping("/list")
	public List<Train> listalltrain(){
		return trainservice.listAllTrain();
	}
	
	
}
