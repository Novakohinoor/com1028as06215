package com.flickfinder.controller;

import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.SQLException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.flickfinder.dao.MovieDAO;
import com.flickfinder.dao.PersonDAO;

import io.javalin.http.Context;

/**
 * TODO: Implement this class
 */
class PersonControllerTest {
private PersonDAO persondao;
private MovieDAO movieDAO;
private Context ctx;
private PersonController personcontroller;

@BeforeEach
public void setUP() {
	persondao = mock(PersonDAO.class);
	movieDAO = mock(MovieDAO.class);
	ctx = mock(Context.class);
	personcontroller = new PersonController(persondao);
	personcontroller.SetMovieDAO(movieDAO);
}

@Test
public void TestGetAllPeople() {
	personcontroller.getAllPeople(ctx);
	try {
		verify(persondao).getAllPeople();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		fail("The test failed/ database error");
	}
}

@Test
public void TestGetAllPeopleByID() {
	when(ctx.pathParam("id")).thenReturn("1");
	personcontroller.getPersonById(ctx);
	try {
		verify(persondao).getPersonById(1);
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		fail("The test failed/ database error");
	}
}
@Test
public void TestThrowsError500ForGetAllPeople() throws SQLException {
	when(persondao.getAllPeople()).thenThrow(new SQLException());
	personcontroller.getAllPeople(ctx);
	verify(ctx).status(500);
}
@Test
public void TestThrowsError404ForGetPeopleByID() throws SQLException {
	when(ctx.pathParam("id")).thenReturn("1");
	when(persondao.getPersonById(1)).thenReturn(null);
	personcontroller.getPersonById(ctx);
	verify(ctx).status(404);
}

@Test
public void TestThrowsError500ForGetAllPeopleByID() throws SQLException {
	when(ctx.pathParam("id")).thenReturn("1");
	when(persondao.getPersonById(1)).thenThrow(new SQLException());
	personcontroller.getPersonById(ctx);
	verify(ctx).status(500);
}

@Test
public void TestGetAllMoviesByPersonStarring() throws SQLException {
	when(ctx.pathParam("id")).thenReturn("1");
	personcontroller.getMoviesStarringPerson(ctx);
	verify(movieDAO).getMoviesStarringPerson(1);
}

@Test
public void TestThrowsError500ForGetAllMoviesByPersonStarring() throws SQLException {
	when(ctx.pathParam("id")).thenReturn("1");
	when(movieDAO.getMoviesStarringPerson(1)).thenThrow(new SQLException());
	personcontroller.getMoviesStarringPerson(ctx);
	verify(ctx).status(500);
}

@Test
public void TestThrowsError404ForGetAllMoviesByPersonStarring() throws SQLException {
	when(ctx.pathParam("id")).thenReturn("1");
	when(movieDAO.getMoviesStarringPerson(1)).thenReturn(null);
	personcontroller.getMoviesStarringPerson(ctx);
	verify(ctx).status(404);
}
}