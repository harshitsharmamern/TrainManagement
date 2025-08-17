package com.TrainManagement.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.TrainManagement.demo.Entity.User;
import com.TrainManagement.demo.Repository.UserRepo;

@Service
public class UserService {

	@Autowired
	private UserRepo userrepository;
	
	public User createUser(User user) {
        return userrepository.save(user);
    }
	
	
	public List<User> getAlluser() {
        return userrepository.findAll();
    }
	
	public User validateUser(String email,String password) {
		User user = userrepository.findByEmail(email);
		
		if(user!=null && user.getPassword().equals(password)) {
			return user;
		}
		return null;
	}
	
	public User useredit(User user) {
//		User userdetail = userrepository.findByEmail(user.getEmail());
//	    
//	    userdetail.setName(user.getName());
//	    userdetail.setPhoneNumber(user.getPhoneNumber());
//	    userdetail.setAddress(user.getAddress());
//	    User newuser = userrepository.save(userdetail);
//	    return newuser;
		User userdetail = userrepository.findByEmail(user.getEmail());
	    if (userdetail == null) {
	        throw new RuntimeException("User not found with email: " + user.getEmail());
	    }

	    // Update only if not null and different
	    if (user.getName() != null && !user.getName().equals(userdetail.getName())) {
	        userdetail.setName(user.getName());
	    }

	    if(user.getPhoneNumber()!=0) {
	    	userdetail.setPhoneNumber(user.getPhoneNumber());
	    }
	    
	    if (user.getAddress() != null && !user.getAddress().equals(userdetail.getAddress())) {
	        userdetail.setAddress(user.getAddress());
	    }

	    return userrepository.save(userdetail);
	}
	
	
}
