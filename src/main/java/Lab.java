

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import util.ConnectionUtil;

/**
 * JDBC stands for Java DataBase Connectivity.  It is utilized to connect our java code with a database.
 * JDBC will allow us to execute SQL statements from java and retrieve the result set of that query to be utilized in java
 *
 * JDBC datatypes to know:
 *  - Connection: Creates an active connection to the database.
 *  - Statement: An object that represents a SQL statement to be executed.
 *  - ResultSet: An object that represents the virtual table return from a query (Only needed for executing DQL statements)
 *
 * Background:
 * Assume we have the following table:
 *      songs table
 *      |   id  |      title        |        artist         |
 *      -----------------------------------------------------
 *      |1      |'Let it be'        |'Beatles'              |
 *      |2      |'Hotel California' |'Eagles'               |
 *      |3      |'Kashmir'          |'Led Zeppelin'         |
 *
 * Assignment: Write JDBC logic in the methods below to achieve the following
 *                  - create a new song in our songs database table
 *                  - retrieve all songs from our database table
 *
 * If this is your first time working with JDBC, I recommend reading through the JDBCWalkthrough file that displays how to use JDBC for a similar scenario.
 */
public class Lab {

    public void createSong(Song song)  {
        //write jdbc code here
        boolean isAdded = false;
		try(Connection connection = ConnectionUtil.getConnection();)
		{
			PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO songs(id, title, artist) VALUES(?, ?, ?)");
			preparedStatement.setInt(1, song.getId());
			preparedStatement.setString(2, song.getTitle());
			preparedStatement.setString(3, song.getArtist());
			
			int rowsAffected = preparedStatement.executeUpdate();
			if(rowsAffected > 0)
			{
				isAdded = true;
			}
            connection.close();
		}
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        //return isAdded;
    }

    public List<Song> getAllSongs(){
        List<Song> songs = new ArrayList<>();

        //write jdbc code here
		try(Connection connection = ConnectionUtil.getConnection();)
		{
			//create a statement
			Statement statement = connection.createStatement();
			//execute statement
			ResultSet resultSet = statement.executeQuery("SELECT * FROM songs");
			//process results
			while(resultSet.next())
			{
                Song temp = new Song();
				temp.setId(resultSet.getInt("id"));
                temp.setTitle(resultSet.getString("title"));
                temp.setArtist(resultSet.getString("Artist"));
                songs.add(temp);
			}
			//close here or no?
			connection.close();
		}
		catch(SQLException ex)
		{
			ex.printStackTrace();
		}
        return songs;
    }
}
