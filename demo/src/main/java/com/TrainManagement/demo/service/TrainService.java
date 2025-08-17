package com.TrainManagement.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.TrainManagement.demo.Entity.Train;
import com.TrainManagement.demo.Repository.Trainrepo;

@Service
public class TrainService {

	@Autowired
	private Trainrepo trainrepo; 
	
    public Train addTrain(Train train) {
//        Train newTrain = new Train();
//        newTrain.setTrainNumber(train.getTrainNumber());
//        newTrain.setTrainName(train.getTrainName());
//        newTrain.setOrigin(train.getOrigin());
//        newTrain.setDestination(train.getDestination());
//        newTrain.setOriginStation(train.getOriginStation());
//        newTrain.setDestinationStation(train.getDestinationStation());
//        newTrain.setDepartureTime(train.getDepartureTime());
//        newTrain.setArrivalTime(train.getArrivalTime());
//        newTrain.setDate(train.getDate());
//        newTrain.setStatus(train.getStatus());

//        newTrain.setClasses(train.getClasses().get());
        // Copy TrainClass safely
//        if (train.getClasses() != null) {
//            TrainClass originalClasses = train.getClasses();
//            TrainClass newClasses = new TrainClass();
//            newClasses.setAcClass(originalClasses.getAcClass());
//            newClasses.setSleeperClass(originalClasses.getSleeperClass());
//            newClasses.setGeneralClass(originalClasses.getGeneralClass());
//            newTrain.setClasses(newClasses);
//        }
          
        // Copy amenities
//        newTrain.setAmenities(train.getAmenities());

//        return trainRepository.save(newTrain);
        return trainrepo.save(train);
        
    }
    
    public List<Train> listAllTrain() {
    	return trainrepo.findAll();
    }

	
	
}

