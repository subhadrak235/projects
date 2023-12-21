package com.supraja.springboot.learnjpaandhibernate.course.jdbc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.supraja.springboot.learnjpaandhibernate.course.Course;

@Component
public class CourseJdbcCommandLineRunner implements CommandLineRunner{
	
	@Autowired
	private CourseJdbcRepository repository;
	
	@Override
	public void run(String... args) throws Exception {
		repository.insert(new Course(1,"AWS","Learn AWS JDBC"));
		repository.insert(new Course(2,"Azure","Learn Azure JDBC"));
		repository.insert(new Course(3,"DevOps","Learn DevOps JDBC"));
		repository.deleteById(1);
		System.out.println(repository.selectById(2l));
		System.out.println(repository.selectById(3l));
	}

}
