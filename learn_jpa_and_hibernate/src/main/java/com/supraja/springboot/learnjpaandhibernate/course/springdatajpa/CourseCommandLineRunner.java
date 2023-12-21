package com.supraja.springboot.learnjpaandhibernate.course.springdatajpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.supraja.springboot.learnjpaandhibernate.course.Course;

@Component
public class CourseCommandLineRunner<CourseSpringDataJpaRepository> implements CommandLineRunner{
	
	@Autowired
	private CourseSpringDataJpaRepository repository;
	
	@Override
	public void run(String... args) throws Exception {
		repository.save(new Course(1,"AWS","Learn AWS JDBC"));
		repository.save(new Course(2,"Azure","Learn Azure JDBC"));
		repository.save(new Course(3,"DevOps","Learn DevOps JDBC"));
		repository.deleteById((long) 1);
		System.out.println(repository.findById(2l));
		System.out.println(repository.findById(3l));
		
	}

}
