package com.supraja.springboot.learnjpaandhibernate.course.springdatajpa;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.supraja.springboot.learnjpaandhibernate.course.Course;
import com.supraja.springboot.learnjpaandhibernate.course.jpa.CourseJPARepository;

@Component
public class CourseCommandLineRunner implements CommandLineRunner{
	
	@Autowired
	private CourseJPARepository repository;
	
	@Override
	public void run(String... args) throws Exception {
		repository.insert(new Course(1,"AWS","Learn AWS JPA"));
		repository.insert(new Course(2,"Azure","Learn Azure JPA"));
		repository.insert(new Course(3,"DevOps","Learn DevOps JPA"));
		repository.deleteById(1);
		System.out.println("Executed First");
		System.out.println(repository.selectById(2l));
		System.out.println(repository.selectById(3l));
	}

}