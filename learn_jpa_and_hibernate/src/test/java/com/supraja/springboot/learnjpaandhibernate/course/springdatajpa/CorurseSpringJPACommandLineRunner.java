package com.supraja.springboot.learnjpaandhibernate.course.springdatajpa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.supraja.springboot.learnjpaandhibernate.course.Author;
import com.supraja.springboot.learnjpaandhibernate.course.Book;



@Component
public class CorurseSpringJPACommandLineRunner implements CommandLineRunner{
	
	@Autowired
	private AuthorsRepository repository;
	
	@Override
	public void run(String... args) throws Exception {
		repository.save(new Author(1l,"Supraja","K"));
		repository.save(new Author(2l,"Supraja","Kotha"));
		repository.save(new Book(1l,"AWS"));
		repository.save(new Book(2l,"Azure"));
		System.out.println(repository.findById(1l));
	}

}