package com.TrainManagement.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.TrainManagement.demo.Entity.User;
import com.TrainManagement.demo.service.UserService;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

	@Autowired
	private  UserService userservice; 
	
    
    @PostMapping("/create")
    public ResponseEntity<?> createUser(@RequestBody User user) {
        // For now, just print or log the user object
        
        try {
        	User addeduser = userservice.createUser(user);
            return ResponseEntity
            		.status(HttpStatus.CREATED) 
            		.body(addeduser);
        	
        } catch (Exception e) {
            return ResponseEntity
        		    .status(HttpStatus.BAD_REQUEST) 
            		.body("Failed to register user: " + e.getMessage());
        }
    }
    
    @PostMapping("/loginuser")
    public ResponseEntity<?> loginuser(@RequestBody User user) {
        
        try {
        	String username = user.getEmail();
        	String password = user.getPassword();
        	
            User existingUser = userservice.validateUser(username, password);

            if (existingUser != null) {
                return ResponseEntity.ok(existingUser); // Login success
            } else {
                return ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED)
                        .body("Invalid email or password");
            }
        } catch (Exception e) {
        	 return ResponseEntity
                     .status(HttpStatus.BAD_REQUEST)
                     .body("Login failed: " + e.getMessage());
        }
    }
    
    @PutMapping("editUser")
    public ResponseEntity<?> UserEdit(@RequestBody User user ) {
    	try {
    		
    	User newuser = userservice.useredit(user);
		 return ResponseEntity.ok(newuser); 
    	}catch(Exception e) {
    		return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Login failed: " + e.getMessage());
    	}
    }
    
    @GetMapping("/getAllUser")
    public List<User> GetAlluser() {
    	return userservice.getAlluser();
    }
    
    
}