package com.supraja.springboot.learnjpaandhibernate.course;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.supraja.springboot.learnjpaandhibernate.course.Course;
import com.supraja.springboot.learnjpaandhibernate.course.jdbc.CourseJdbcRepository;

@Component
public class CourseJdbcCommandLineRunner implements CommandLineRunner{
	
	@Autowired
	private CourseJdbcRepository repository;
	
	@Override
	public void run(String... args) throws Exception {
		repository.insert(new Course(1,"AWS","Learn AWS"));
		repository.insert(new Course(2,"Azure","Learn Azure"));
		repository.insert(new Course(3,"DevOps","Learn DevOps"));
		repository.deleteById(1);
		System.out.println(repository.selectById(2l));
		System.out.println(repository.selectById(3l));
	}

}
