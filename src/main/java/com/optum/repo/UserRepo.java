package com.optum.repo;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.optum.beans.User;
import com.optum.dto.UserDto;

@Repository
public interface UserRepo extends CrudRepository<User, Long> {

	
	@Query("select new com.optum.dto.UserDto(id, firstName, lastName, emailId,  "
			+ "mobileNumber,password) from User where emailId=:emailId")
	public UserDto findByEmailUser(@Param(value = "emailId") String emailId) ;
	
}
