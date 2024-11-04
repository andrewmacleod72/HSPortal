//Imports
import java.sql.*;

public class DbConnect {
    private static Connection mysqlConn = null;
    static {
        String url = "jdbc:mysql://devweb2024.cis.strath.ac.uk/"; //URL
        String dbName = "kbb22155"; //DataBase NAME
        String user = "kbb22155"; // USERNAME
        String password = "eihoPe7oot2h"; // PASSWORD
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            mysqlConn = DriverManager.getConnection(url + dbName, user, password);
            System.out.println("MySQL DB, connection successful");
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    } public static Connection getMysqlConnection() {
        return mysqlConn;
    }
}