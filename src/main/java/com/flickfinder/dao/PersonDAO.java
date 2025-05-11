package com.flickfinder.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;

import com.flickfinder.model.Movie;
import com.flickfinder.model.Person;
import com.flickfinder.util.Database;

/**
 * TODO: Implement this class
 * 
 */
public class PersonDAO {
	private Connection connection;

	// for the must have requirements, you will need to implement the following
	// methods:
	// - getAllPeople()
	// - getPersonById(int id)
	// you will add further methods for the more advanced tasks; however, ensure your have completed 
	// the must have requirements before you start these.  
    public PersonDAO(){
    	Database database = Database.getInstance();
    	this.connection = database.getConnection();
    }
    
    public List<Person> getAllPeople() throws SQLException {
    	List<Person> list = new ArrayList<>();
    	Statement stmt = connection.createStatement();
    	ResultSet result = stmt.executeQuery("SELECT * FROM people LIMIT 50");
    	while (result.next()){
    		list.add(new Person(result.getInt("id"), result.getString("name"),result.getInt("birth")));
    	}
    	return list;
    }
    
    public List<Person> getAllPeoplebyLimit(int limit) throws SQLException {
		List<Person> person = new ArrayList<>();
		
        if(limit <= 0) {
        	return person;
        }
		Statement statement = connection.createStatement();
		
		// I've set the limit to 10 for development purposes - you should do the same.
		ResultSet rs = statement.executeQuery("select * from people LIMIT "+ limit);
		
		while (rs.next()) {
			person.add(new Person(rs.getInt("id"), rs.getString("name"),rs.getInt("birth")));
		}

		return person;
	}
    
    public Person getPersonById(int id) throws SQLException {
    	Person person = null;
    	PreparedStatement stmt = connection.prepareStatement("SELECT * FROM people WHERE id = ?");
    	stmt.setInt(1, id);
    	ResultSet result = stmt.executeQuery();
    	if (result.next()) {
    		person = new Person(result.getInt("id"), result.getString("name"),result.getInt("birth"));
    	}
    	return person;
    }
	public List<Person> getPeopleByMovieId(int id) throws SQLException {
		List<Person> person = new ArrayList<>();
		//PersonDAO persondao = new PersonDAO();
		
		String statement = "select * from stars where movie_id = ?";
		PreparedStatement ps = connection.prepareStatement(statement);
		ps.setInt(1, id);
		ResultSet rs = ps.executeQuery();
       while (rs.next()) {
    	   person.add(getPersonById(rs.getInt("person_id")));
       }
      
		return person;
	}
     
}
