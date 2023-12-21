package com.example.liquibasedemo.liquibasedemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("person")
public class Controller {
    @Autowired
    private PersonRepository personRepository;
    @PostMapping("addperson")
    public String createPerson(@RequestBody Person person)
    {
        personRepository.save(person);
        return "Details saved succesfully";
    }
   @GetMapping("persons")
    public List<Person> getAll()
   {
       return  personRepository.findAll();
   }
}
