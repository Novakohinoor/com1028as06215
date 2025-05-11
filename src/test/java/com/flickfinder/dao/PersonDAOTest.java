package com.flickfinder.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.sql.SQLException;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.flickfinder.model.Person;
import com.flickfinder.util.Database;
import com.flickfinder.util.Seeder;

/**
 * TODO: Implement this class
 */
class PersonDAOTest {

	private PersonDAO persondao;
	private Seeder seeder;
	
	@BeforeEach
	public void setUp() {
		String url = "jdbc:sqlite::memory:";
		seeder = new Seeder(url);
		Database.getInstance(seeder.getConnection());
		persondao = new PersonDAO();
	}
	
	@Test
	public void TestGetAllPeople() {
		try {
			List<Person> list = persondao.getAllPeople();
			assertEquals(5,list.size()); //since in the seeder class there are only 5 people in the table therefore only 5 should be the size of the list
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			fail("Test failed because of SQL error/Exception");
		}
	}
	
	@Test
	public void TestGetPeoplebyId() {
		try {
			Person person = persondao.getPersonById(1);
			assertEquals("Tim Robbins",person.getName());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			fail("Test failed because of SQL error/Exception");
		}
	}
	
	@Test
	public void TestGetPeoplebyInvalidId() {
		try {
			Person person = persondao.getPersonById(100000);
			assertEquals(null,person);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			fail("Test failed because of SQL error/Exception");
		}
	}
	
	@Test
	public void TestGetAllPeopleByLimit() {
		try {
			List<Person> list = persondao.getAllPeoplebyLimit(4);
			assertEquals(4,list.size()); //since in the seeder class there are only 5 people in the table therefore only 5 should be the size of the list
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			fail("Test failed because of SQL error/Exception");
		}
	}
	@Test
	public void TestGetAllPeopleByInvlaidLimit() {
		try {
			List<Person> list = persondao.getAllPeoplebyLimit(-4);
			assertEquals(0,list.size());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			fail("Test failed because of SQL error/Exception");
		}
	}
	@Test
	public void getMoviePeopleById() {
		try {
			List<Person> list = persondao.getPeopleByMovieId(1);
			assertEquals(2,list.size()); //since in the seeder class there are only 5 people in the table therefore only 5 should be the size of the list
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			fail("Test failed because of SQL error/Exception");
		}
	}
	
	@Test
	public void getMoviePeopleByInvalidId() {
		try {
			List<Person> list = persondao.getPeopleByMovieId(-1);
			assertEquals(0,list.size()); //since in the seeder class there are only 5 people in the table therefore only 5 should be the size of the list
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			fail("Test failed because of SQL error/Exception");
		}
	}
	@AfterEach
	public void tearDown() {
		seeder.closeConnection();
	}
}