package com.optum.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.optum.beans.LoginResponse;
import com.optum.beans.User;
import com.optum.dto.UserDto;
import com.optum.repo.UserRepo;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class UserController {

	@Autowired
	private UserRepo userRepo;
	
	@GetMapping("/getDummyUser")
	public List<User> viewUser() {
		List<User> list = new ArrayList<>();
		list.add(new User(1,"Naresh", "Goud", "naresh@gmail.com", "9849343100",  "****"));
		 
		return list;
	}

	@GetMapping("/getUser")
	public Optional<User> getUserById() {
		return userRepo.findById(1L);
	}

	@PostMapping("/loginUser")
	public LoginResponse loginUser(@RequestBody User user) {
		LoginResponse lResp = new LoginResponse("Invalid User", false);
		System.out.println(user.getEmailId());
		UserDto dbResp =  userRepo.findByEmailUser(user.getEmailId())  ;
;
		System.out.println(dbResp);	
		if (dbResp.getEmailId().equals(user.getEmailId()) && dbResp.getPassword().equals(user.getPassword())) {
			lResp.setMessage("Valid User");
			lResp.setValidUser(true);
			System.out.println("Valid User.........");
		}

		return lResp;
	}

	@PostMapping("/registerUser")
	public User registerUser(@RequestBody User user) {
		System.out.println("User registraion successfull");
		return user;
	}
}
