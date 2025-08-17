package com.TrainManagement.demo.Entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Data
@Table(name = "users")
public class User {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto increment primary key
	    private Long id;

	    private String name;
	    private String email;
	    private long phoneNumber;
	    
	    private String address;
	    
	    @JsonFormat(pattern = "dd-MM-yyyy")
	    private LocalDate dob;
	    
	    private String password;
	    private String confirmpassword;
	    
	    private String gender;
	    
	    private String role;
 
	
}
