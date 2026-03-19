  /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;
import java.sql.*;

/**
 *
 * @author alice
 */
public class ConnectionProvider {
    
    public static void main(String[] args){
        connect(); // Calls the connect method to establish a connection
    }
    // Method to establish a connection to the SQLite database
    public static Connection connect(){ 
        Connection connection = null;// initialise the Connection object
        
        try{
            // database URL indicating SQLite file path
            String url = "jdbc:sqlite:/Users/alice/Desktop/IA/src/GUI/info.db";
            connection = DriverManager.getConnection(url);
            System.out.println("Connection to SQLite has been established");
            
        }catch(SQLException e){
            e.getMessage();// retrieves the error message if the connection fails
        } 
        
        return connection;// returns the established connection object
    }
    
}
