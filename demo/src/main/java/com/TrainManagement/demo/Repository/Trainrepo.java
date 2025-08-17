package com.TrainManagement.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TrainManagement.demo.Entity.Train;

@Repository
public interface Trainrepo extends JpaRepository<Train, Long> {
	
}