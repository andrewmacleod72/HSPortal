package repos;

import com.mysql.cj.xdevapi.AddResult;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TeacherRepo extends BaseRepo {

    public String getDOB(String teacherID) {
        String query = "SELECT DOB FROM Teacher WHERE TeacherID = " + teacherID;
        return executeQuery(query, "DOB");
    }

    public String getSchoolID(String teacherID) {
        String query = "SELECT SchoolID FROM Teacher WHERE TeacherID = " + teacherID;
        return executeQuery(query, "SchoolID");
    }

    public String getFirstname(String teacherID) {
        String query = "SELECT firstname FROM Teacher WHERE TeacherID = " + teacherID;
        return executeQuery(query, "firstname");
    }

    public String getSurname(String teacherID) {
        String query = "SELECT surname FROM Teacher WHERE TeacherID = " + teacherID;
        return executeQuery(query, "surname");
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


    public Boolean addTeacherDetails(String DOB, String SchoolID, String firstname, String surname, String email) {
        String TeacherID = getTeacherID(email);
        if (TeacherID == null) {
            return false;
        }
        String query = "INSERT INTO Teacher (TeacherID, DOB, SchoolID, firstname, surname) " +
                "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, TeacherID);
            preparedStatement.setString(2, DOB);
            preparedStatement.setString(3, SchoolID);
            preparedStatement.setString(4, firstname);
            preparedStatement.setString(5, surname);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public String getTeacherID(String email) {
        String query = "SELECT UserID FROM User WHERE Email = ?";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, email);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getString("UserID");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Boolean addTeacher(String DOB, String SchoolID, String firstname, String surname, String address, String email, String password) {
        String role = "Teacher";
        String query = "INSERT INTO User (Address, Email, Role, Password, SchoolID) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, address);
            preparedStatement.setString(2, email);
            preparedStatement.setString(3, role);
            preparedStatement.setString(4, password);
            preparedStatement.setString(5, SchoolID);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0 && addTeacherDetails(DOB, SchoolID, firstname, surname, email);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
