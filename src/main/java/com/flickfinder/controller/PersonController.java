package com.flickfinder.controller;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.flickfinder.dao.MovieDAO;
import com.flickfinder.dao.PersonDAO;
import com.flickfinder.model.Movie;
import com.flickfinder.model.Person;

import io.javalin.http.Context;

public class PersonController {
	private final PersonDAO persondao;
	private MovieDAO movieDAO;
	
	public PersonController(PersonDAO persondao){
		this.persondao = persondao;
	}
	
	public void SetMovieDAO(MovieDAO movieDAO) {
		this.movieDAO = movieDAO;
	}
	
	public void getAllPeople(Context ctx) {
		List<Person> list = new ArrayList<>();
		try {
			String limit = ctx.queryParam("limit");
			if(limit != null) {
			int intlimit = Integer.parseInt(limit);
			list = persondao.getAllPeoplebyLimit(intlimit);
			}
			else {
				list = persondao.getAllPeople();
			}
           ctx.json(list);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			ctx.status(500);
			ctx.result("Database error");
		}
	}
	public void getPersonById(Context ctx) {
		int id = Integer.parseInt(ctx.pathParam("id"));
		try {
			Person person = persondao.getPersonById(id);
			if (person == null) {
				ctx.status(404);
				ctx.result("the person was not found");
				return;
			}
			ctx.json(person);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ctx.status(500);
			ctx.result("internal server error");
			e.printStackTrace();
		}
	}
	
	public void getMoviesStarringPerson(Context ctx) {
		int id = Integer.parseInt(ctx.pathParam("id"));
		try {
			List <Movie> movie = movieDAO.getMoviesStarringPerson(id);
			if (movie == null || movie.isEmpty()) {
				ctx.status(404);
				ctx.result("movie not found");
				return;
			}
			ctx.json(movie);
		} catch (SQLException e) {
			ctx.status(500);
			ctx.result("Database error");
			e.printStackTrace();
		}
	}
	

	// to complete the must-have requirements you need to add the following methods:
	// getAllPeople
	// getPersonById
	// you will add further methods for the more advanced tasks; however, ensure your have completed 
	// the must have requirements before you start these.  

}