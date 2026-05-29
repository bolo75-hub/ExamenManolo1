package com.example.demo.domain;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
/**

@author diego
may 29, 2026

*/
// annotation @entity associates a class with a table in the database
@Entity
//@Data annotation indicates lombok library that
//generate all the getters and the setters for this class
@Data
@AllArgsConstructor
public class User {
 
	//fields
	@Id// the framework is going to use the annotation to create the table in the database
	@GeneratedValue(strategy = GenerationType.IDENTITY)//Is to specific a increment value of ID( this annotation is optional)
	private long id;

	private String name;

	private String password;
	//The money that the user has in his account
	private double balance;

	private boolean isVIP;

    private String email;

    private int age;

    private String countryCode;

    private String status;

    

	public User(long id) {
		this.id = id;
	}
}
