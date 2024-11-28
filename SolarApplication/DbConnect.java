import java.sql.*;
import java.util.ArrayList;
import java.util.List;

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

//    query method that executes SELECT query's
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

    public List<String> viewCurriculum(String studentID) {

        List<String> subjectNames = new ArrayList<>();
        List<String> subjects = new ArrayList<>();

        // gets all SubjectID from Curriculum where StudentID matches in list
        String query = "SELECT SubjectID FROM Curriculum WHERE StudentID = ?";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, studentID);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    subjects.add(resultSet.getString("SubjectID"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        /*
            //uncomment below to return the list of subject ids
            return subjects
         */

        // gets all subjectNames from list of SubjectIDs and adds to list
        String namesQuery = "SELECT SubjectName FROM Subject WHERE SubjectID = ?";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(namesQuery)) {
            for (String s : subjects) {
                preparedStatement.setString(1, s);
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        subjectNames.add(resultSet.getString("SubjectName"));
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return subjectNames; // Return the list of SubjectNames
    }



//    School Sign up

    public String viewSchools() {
        String query = "SELECT SchoolName FROM SchoolManager";
        return executeQuery(query, "SchoolName");
    }

    public Boolean signUpSchool(String schoolName, String address, String phone, String email, String password) {
        int status = 0; // School initially pending approval
        String query = "INSERT INTO SchoolManager (SchoolName, Address, PhoneNumber, Email, status) " +
                "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, schoolName);
            preparedStatement.setString(2, address);
            preparedStatement.setString(3, phone);
            preparedStatement.setString(4, email);
            preparedStatement.setInt(5, status);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0 && addManagerDetails(address, email, password);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public String getManagerSchoolID(String email) {
        String query = "SELECT SchoolID FROM SchoolManager WHERE Email = ?";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, email); // Bind email securely

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getString("SchoolID");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Boolean addManagerDetails(String address, String email, String password) {
        String schoolID = getManagerSchoolID(email);
        if (schoolID == null) {
            return false;
        }
        String query = "INSERT INTO User (Address, Email, Password, SchoolID) VALUES (?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, address);
            preparedStatement.setString(2, email);
            preparedStatement.setString(3, password);
            preparedStatement.setString(4, schoolID);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // sets status to 1 if school is approved
    public Boolean approveSchool(String schoolID, String userID) {
        if (schoolID == null || schoolID.isEmpty()) {
            return false;
        }

        String query = "UPDATE SchoolManager SET status = 1 WHERE SchoolID = ?";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, schoolID);
            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // implemented to delete the school from table instead of keeping field with diff status
    public Boolean rejectSchool(String schoolID, String userID){
        if (schoolID == null || schoolID.isEmpty()) {
            return false;
        }

        String query = "DELETE FROM SchoolManager WHERE SchoolID = ?";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, schoolID);
            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // SETTERS

    //    query method that executes UPDATE, INSERT, DELETE query's
    public boolean executeChangeQuery(String query) {
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Increments students merit by 1
    public boolean updateMerit(String studentID){
        String query = "UPDATE Student SET Merit = Merit + 1 WHERE StudentID = " + studentID;
        return (executeChangeQuery(query));
    }

    // Increments students Demerit by 1
    public boolean updateDemerit(String studentID){
        String query = "UPDATE Student SET Demerit = Demerit + 1 WHERE StudentID = " + studentID;
        return (executeChangeQuery(query));
    }

    // SUBJECTS

    public Boolean addSubject(String name, String max, String pass, String core, String schoolID) {
        String query = "INSERT INTO Subject (SubjectName, MaxMarks, PassMarks, CoreSubject, SchoolID) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, max);
            preparedStatement.setString(3, pass);
            preparedStatement.setString(4, core);
            preparedStatement.setString(5, schoolID);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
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
