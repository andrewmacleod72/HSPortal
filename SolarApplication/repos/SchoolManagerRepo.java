package repos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SchoolManagerRepo extends BaseRepo {

    public String getSchoolName(String schoolID) {
        String query = "SELECT SchoolName FROM SchoolManager WHERE SchoolID = '" + schoolID + "'";
        return executeQuery(query, "SchoolName");
    }

    public String getAddress(String schoolID) {
        String query = "SELECT Address FROM SchoolManager WHERE SchoolID = '" + schoolID + "'";
        return executeQuery(query, "Address");
    }

    public String getPhoneNumber(String schoolID) {
        String query = "SELECT PhoneNumber FROM SchoolManager WHERE SchoolID = '" + schoolID + "'";
        return executeQuery(query, "PhoneNumber");
    }

    public String getEmail(String schoolID) {
        String query = "SELECT Email FROM SchoolManager WHERE SchoolID = '" + schoolID + "'";
        return executeQuery(query, "Email");
    }

    public String getStatus(String schoolID) {
        String query = "SELECT status FROM SchoolManager WHERE SchoolID = '" + schoolID + "'";
        return executeQuery(query, "status");
    }

    public Integer getOptionalSubjectsMax(String schoolID) {
        String query = "SELECT optionalSubjectsMax FROM SchoolManager WHERE SchoolID = '" + schoolID + "'";
        return Integer.parseInt(executeQuery(query, "optionalSubjectsMax"));
    }

    public Integer getOptionalSubjectsMin(String schoolID) {
        String query = "SELECT optionalSubjectsMin FROM SchoolManager WHERE SchoolID = '" + schoolID + "'";
        return Integer.parseInt(executeQuery(query, "optionalSubjectsMin"));
    }

    public Integer getSubjectPassedReq(String schoolID) {
        String query = "SELECT subjectPassedReq FROM SchoolManager WHERE SchoolID = '" + schoolID + "'";
        return Integer.parseInt(executeQuery(query, "subjectPassedReq"));
    }

    public Integer getSchoolID(String schoolID) {
        String query = "SELECT schoolid FROM SchoolManager WHERE  = '" + schoolID + "'";
        return Integer.parseInt(executeQuery(query, "subjectPassedReq"));
    }

    //    School Sign up
        public Boolean signUpSchool(String schoolName, String address, String phone, String email, String password) {
        String role = "Manager";
        String query = "INSERT INTO User (Address, Email, Role, Password) VALUES (?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, address);
            preparedStatement.setString(2, email);
            preparedStatement.setString(3, role);
            preparedStatement.setString(4, password);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0 && addManagerDetails(schoolName, phone, address, email);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Boolean addManagerDetails(String schoolName, String address, String phone, String email) {
        int status = 0; // School initially pending approval
        String schoolID = getManagerSchoolID(email);
        if (schoolID == null) {
            return false;
        }
        String query = "INSERT INTO SchoolManager (SchoolID, SchoolName, Address, PhoneNumber, Email, status) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, schoolID);
            preparedStatement.setString(2, schoolName);
            preparedStatement.setString(3, address);
            preparedStatement.setString(4, phone);
            preparedStatement.setString(5, email);
            preparedStatement.setInt(6, status);

            int rowsAffected = preparedStatement.executeUpdate();
            String updateUserID = "UPDATE User SET SchoolID = ? WHERE UserID = ?";
            try (PreparedStatement updateStatement = mysqlConn.prepareStatement(updateUserID)) {
                updateStatement.setString(1, schoolID);
                updateStatement.setString(2, schoolID);
                updateStatement.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ADDING TEACHER METHODS BELOW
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

    public String getManagerSchoolID(String email) {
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
    public Boolean rejectSchool(String schoolID, String userID) {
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
}
