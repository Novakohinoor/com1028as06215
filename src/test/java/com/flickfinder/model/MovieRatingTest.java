package com.flickfinder.model;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class MovieRatingTest {
private MovieRating movierating;
	@BeforeEach
	public void setUp() {
		movierating = new MovieRating(1, "Toy Story 2", 1999, 7.9, 578200);
	}
	
	@Test
	public void TestMovieRatingObjectCreation() {
		assertEquals(1,movierating.getId());
		assertEquals("Toy Story 2",movierating.getTitle());
		assertEquals(1999, movierating.getYear());
		assertEquals(7.9, movierating.getRating());
		assertEquals(578200, movierating.getVotes());
	}
	
	@Test
	public void TestMovieRatingSetters() {
		movierating.setId(2);
		movierating.setRating(7.8);
		
		assertEquals(2, movierating.getId());
		assertEquals(7.8, movierating.getRating());
		assertEquals("Toy Story 2", movierating.getTitle());
	}
}
