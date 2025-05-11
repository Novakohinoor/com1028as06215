package com.flickfinder.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * 
 * TODO: Implement this class
 * 
 */

class PersonTest {
private Person person;
	@BeforeEach
	public void setUp() {
		person = new Person(1, "Raghav Sharma", 2006);
	}
	
	@Test
	public void TestPersonObjectCreation() {
		assertEquals(1,person.getId());
		assertEquals("Raghav Sharma", person.getName());
		assertEquals(2006, person.getBirthYear());
	}
	
	@Test
	public void TestPersonSetters() {
		person.setId(3);
		person.setName("Sai ganesh vicknaraja");
		person.setBirthYear(2005);
		
		assertEquals(3,person.getId());
		assertEquals("Sai ganesh vicknaraja", person.getName());
		assertEquals(2005, person.getBirthYear());	
	}
	

}