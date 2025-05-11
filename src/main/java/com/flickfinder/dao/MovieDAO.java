package com.flickfinder.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.flickfinder.model.Movie;
import com.flickfinder.model.MovieRating;
import com.flickfinder.model.Person;
import com.flickfinder.util.Database;

/**
 * The Data Access Object for the Movie table.
 * 
 * This class is responsible for getting data from the Movies table in the
 * database.
 * 
 */
public class MovieDAO {

	/**
	 * The connection to the database.
	 */
	private final Connection connection;
    
	/**
	 * Constructs a SQLiteMovieDAO object and gets the database connection.
	 * 
	 */
	public MovieDAO() {
		Database database = Database.getInstance();
		connection = database.getConnection();
	}

	/**
	 * Returns a list of all movies in the database.
	 * 
	 * @return a list of all movies in the database
	 * @throws SQLException if a database error occurs
	 */

	public List<Movie> getAllMovies() throws SQLException {
		List<Movie> movies = new ArrayList<>();
		

		Statement statement = connection.createStatement();
		
		// I've set the limit to 10 for development purposes - you should do the same.
		ResultSet rs = statement.executeQuery("select * from movies LIMIT 50");
		
		while (rs.next()) {
			movies.add(new Movie(rs.getInt("id"), rs.getString("title"), rs.getInt("year")));
		}

		return movies;
	}
	public List<Movie> getAllMoviesbyLimit(int limit) throws SQLException {
		List<Movie> movies = new ArrayList<>();
		
		if(limit <= 0) {
			return movies;
		}
		Statement statement = connection.createStatement();
		// I've set the limit to 10 for development purposes - you should do the same.
		ResultSet rs = statement.executeQuery("select * from movies LIMIT "+ limit);
		
		while (rs.next()) {
			movies.add(new Movie(rs.getInt("id"), rs.getString("title"), rs.getInt("year")));
		}

		return movies;
	}

	/**
	 * Returns the movie with the specified id.
	 * 
	 * @param id the id of the movie
	 * @return the movie with the specified id
	 * @throws SQLException if a database error occurs
	 */
	public Movie getMovieById(int id) throws SQLException {

		String statement = "select * from movies where id = ?";
		PreparedStatement ps = connection.prepareStatement(statement);
		ps.setInt(1, id);
		ResultSet rs = ps.executeQuery();

		if (rs.next()) {

			return new Movie(rs.getInt("id"), rs.getString("title"), rs.getInt("year"));
		}
		
		// return null if the id does not return a movie.

		return null;

	}
	private MovieRating getMovieRatingById(int id, String title, int year, boolean votestatus) throws SQLException {
		int votelimit; //private method only used in this class
        if (!votestatus) {
		votelimit = 1000;
        }else {
        votelimit = 100;
        }
        String statement =	"SELECT * FROM ratings WHERE movie_id = ? AND votes >= " + votelimit;
		PreparedStatement ps = connection.prepareStatement(statement);
		ps.setInt(1, id);
		ResultSet rs = ps.executeQuery();

		if (rs.next()) {

			return new MovieRating(id, title, year, rs.getDouble("rating"), rs.getInt("votes"));
		}
		
		// return null if the id does not return a movie.

		return null;

	}
	
     public List<Movie>getMoviesStarringPerson(int id) throws SQLException {
    	 List<Movie> movie = new ArrayList<>();
    	 String statement = "select * from stars where person_id = ?";
 		PreparedStatement ps = connection.prepareStatement(statement);
 		ps.setInt(1, id);
 		ResultSet rs = ps.executeQuery();
 		while (rs.next()) {
 			movie.add(getMovieById(rs.getInt("movie_id")));
 		}
    	 return movie;
     }
     
     public List<MovieRating> getMoviesRatingsByYear(int year, boolean votes) throws SQLException{
    	 List<MovieRating> movie = new ArrayList<>();
    	 String statement = "SELECT * FROM movies WHERE year = ? LIMIT 130";
    	 PreparedStatement ps = connection.prepareStatement(statement);
  		ps.setInt(1, year);
  		ResultSet rs = ps.executeQuery();
  		while(rs.next()) {
  			if ((getMovieRatingById(rs.getInt("id"),rs.getString("title"), year, votes) != null)){
  			movie.add(getMovieRatingById(rs.getInt("id"),rs.getString("title"), year, votes));
  			}
  		}
  		Collections.sort(movie, (o1, o2) -> Double.compare(o2.getRating(), o1.getRating()));
  		 if (movie.size() > 50) {
  	        return movie.subList(0, 50); // Get top 50
  	    }
    	 return movie;
     }
     
     public List<MovieRating> getMoviesRatingsByYearLimit(int year, int Limit, boolean vote) throws SQLException{
    	 List<MovieRating> movie = new ArrayList<>();
    	 String statement = "SELECT * FROM movies WHERE year = ? LIMIT 130";
    	 PreparedStatement ps = connection.prepareStatement(statement);
  		ps.setInt(1, year);
  		ResultSet rs = ps.executeQuery();
  		while(rs.next()) {
  			if ((getMovieRatingById(rs.getInt("id"),rs.getString("title"), year, vote) != null)){
  			movie.add(getMovieRatingById(rs.getInt("id"),rs.getString("title"), year, vote));
  			}
  		}
  		Collections.sort(movie, (o1, o2) -> Double.compare(o2.getRating(), o1.getRating()));
  	  if (Limit > 0) {
          return movie.subList(0, Limit); // Ensure the list doesn't exceed the total available movies
      } else  {
          return movie.subList(0, 50); // Get top 50 movies if Limit is negative
      }
 
     }
     
}
