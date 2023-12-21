package com.supraja.springboot.learnjpaandhibernate.course.springdatajpa;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.supraja.springboot.learnjpaandhibernate.course.Author;
import com.supraja.springboot.learnjpaandhibernate.course.Book;
import com.supraja.springboot.learnjpaandhibernate.course.Course;


@Repository
public interface AuthorsRepository extends JpaRepository<Author, Long>, JpaSpecificationExecutor<Author> {

	void save(Book book);
	
	
}
	
		
