package com.supraja.rest.webservices.restfulwebservices.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.supraja.rest.webservices.restfulwebservices.user.User;

public interface UserRepository extends  JpaRepository<User,Integer>
{
    
	
	
}
