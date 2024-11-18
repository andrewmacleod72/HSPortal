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

    private boolean validate(String[] values, String query) {
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            for (int i = 0; i < values.length; i++) {
                preparedStatement.setString(i + 1, values[i]); // Set each parameter in the query
            }
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next();
            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean validateUsername(String userID) {
        String query = "SELECT * FROM User WHERE UserID = ?";
        return validate(new String[]{userID}, query);
    }

    public boolean validatePassword(String password, String userID) {
        String query = "SELECT * FROM User WHERE password = ? AND userID = ?";
        return validate(new String[]{password, userID}, query);
    }


    public String executeQuery(String query, String columnName) {
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            if (resultSet.next()) {
                return resultSet.getString(columnName);
            } else {
                return null;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getRole(String userID){
        String query = "SELECT Role FROM User WHERE UserID = " + userID;
        return executeQuery(query, "Role");
    }

    public String getAddress(String userID){
        String query = "SELECT Address FROM User WHERE UserID = " + userID;
        return executeQuery(query, "Address");
    }

    public String getEmail(String userID){
        String query = "SELECT Email FROM User WHERE UserID = " + userID;
        return executeQuery(query, "Email");
    }

    public String getSchoolID(String userID){
        String query = "SELECT SchoolID FROM User WHERE UserID = " + userID;
        return executeQuery(query, "SchoolID");
    }

    public String getFirstName(String userID){
        String query = "SELECT firstName FROM Student WHERE StudentID = " + userID;
        return executeQuery(query, "firstName");
    }

    public String getLastName(String userID){
        String query = "SELECT lastName FROM Student WHERE StudentID = " + userID;
        return executeQuery(query, "lastName");
    }

    public String getMerit(String userID){
        String query = "SELECT Merit FROM Student WHERE StudentID = " + userID;
        return executeQuery(query, "Merit");
    }

    public String getDemerit(String userID){
        String query = "SELECT Demerit FROM Student WHERE StudentID = " + userID;
        return executeQuery(query, "Demerit");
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
