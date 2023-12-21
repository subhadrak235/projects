package com.supraja.springboot.learnjpaandhibernate.course;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;

@Entity
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String firstName;

    private String lastName;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "lastName", referencedColumnName = "id")
    private List<Book> books;

//    CREATE TABLE Orders (
//    	    OrderID int NOT NULL,
//    	    OrderNumber int NOT NULL,
//    	    PersonID int,
//    	    PRIMARY KEY (OrderID),
//    	    FOREIGN KEY (PersonID) REFERENCES Persons(PersonID)
//    	);
//    CREATE TABLE Orders (
//    	    OrderID int NOT NULL PRIMARY KEY,
//    	    OrderNumber int NOT NULL,
//    	    PersonID int FOREIGN KEY REFERENCES Persons(PersonID)
//    	);
//    
    
    
    
    
	public long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public List<Book> getBooks() {
		return books;
	}

	public void setBooks(List<Book> books) {
		this.books = books;
	}

	public Author(long id, String firstName, String lastName) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
	}
	public Author() {
		super();
	}

    // getters and setters
    
}