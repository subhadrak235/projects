package com.supraja.springboot.learnspringboot;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {
	// /Courses
	//course: id,name,author
	@RequestMapping("/courses")
	public List<Course> retrieveAllCourses()
	{
		return Arrays.asList(new Course(1,"Learn AWS","AWS Dev"),
				new Course(2,"DevOps","Dev"),
				new Course(3,"Azure","ADev"),
				new Course(4,"Cloud","CDev"),
				new Course(5,"Big Data","BData"),
				new Course(6,"Data Science","DScience")
				);
	}

}
