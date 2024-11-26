package db;

import java.sql.*;

public class DbConnect {
    private static Connection mysqlConn = null;

    static {
        String url = "jdbc:mysql://devweb2024.cis.strath.ac.uk/";
        String dbName = "kbb22155";
        String user = "kbb22155";
        String password = "eihoPe7oot2h";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            mysqlConn = DriverManager.getConnection(url + dbName, user, password);
            System.out.println("MySQL DB, connection successful");
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    public static Connection getMysqlConnection() {
        return mysqlConn;
    }

    public void closeConnection() {
        try {
            if (mysqlConn != null && !mysqlConn.isClosed()) {
                mysqlConn.close();
                System.out.println("Connection closed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
