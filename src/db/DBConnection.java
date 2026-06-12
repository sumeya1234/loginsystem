package db; 
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
 
public class DBConnection {

    private static final String HOST     = "localhost";
    private static final String PORT     = "3306";
    private static final String DATABASE = "registration";
    private static final String USERNAME = "javaroot";       
    private static final String PASSWORD = "GjBa_WEr8xYr5S*o";           
 
    private static final String URL =
            "jdbc:mysql://" + HOST + ":" + PORT + "/" + DATABASE ;

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(e);
        }
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
 
    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            System.out.println("Connection successful: " + conn.getMetaData().getURL());
        } catch (SQLException e) {
            System.err.println("Connection failed: " + e.getMessage());
        }
    }
}