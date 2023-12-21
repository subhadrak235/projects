package com.recipeeasy.user_service.controller;

import com.recipeeasy.user_service.model.Users;
import com.recipeeasy.user_service.repository.UsersRepository;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "User Controller")
@RequestMapping("/api/recipeasy")
@Hidden
public class UsersController {
    @Autowired
    private UsersRepository usersRepository;
    public UsersController(UsersRepository usersRepository)
    {
        this.usersRepository=usersRepository;
    }
    @PostMapping("/users")
    public String addUserData(@RequestBody Users signupUserEntity)
    {
        if(usersRepository.existsByEmail(signupUserEntity.getEmail()) ||
               usersRepository.existsByfirstName(signupUserEntity.getFirstName()))
            return "User Name or Email already exists";
        else
        {
            usersRepository.save(signupUserEntity);
            return "User Details are saved successfully with User Id:" + signupUserEntity.getUserId();
        }
    }
    @GetMapping("/users")
    public List<Users> getUserData()
    {
            return usersRepository.findAll();
    }
    @GetMapping("/")
    public String google()
    {
        return "Welcome to Google..!";
    }
}
