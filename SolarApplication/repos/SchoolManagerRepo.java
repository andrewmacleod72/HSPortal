package repos;

import java.security.cert.Certificate;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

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

    public int getStatus(String schoolID) {
        String query = "SELECT status FROM SchoolManager WHERE SchoolID = '" + schoolID + "'";
        return Integer.parseInt(executeQuery(query, "status"));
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

    public boolean updateOptSubjectsMax(String SchoolID, String optSubjMax){
        String query = "UPDATE SchoolManager SET optionalSubjectsMax = " +  optSubjMax + " WHERE SchoolID = " + SchoolID;
        return (executeChangeQuery(query));
    }

    public boolean updateOptSubjectsMin(String SchoolID, String optSubjMin){
        String query = "UPDATE SchoolManager SET optionalSubjectsMin = " +  optSubjMin + " WHERE SchoolID = " + SchoolID;
        return (executeChangeQuery(query));
    }

    public boolean updateSubjectsReq(String SchoolID, String subjReq){
        String query = "UPDATE SchoolManager SET subjectPassedReq = " +  subjReq + " WHERE SchoolID = " + SchoolID;
        return (executeChangeQuery(query));
    }

    public Boolean signUpSchool(String schoolName, String address, String phone, String email, String password) {
        String role = "Manager";
        String query = "INSERT INTO User (Address, Email, Role, Password) VALUES (?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, address);
            preparedStatement.setString(2, email);
            preparedStatement.setString(3, role);
            preparedStatement.setString(4, password);

            System.out.println("Inserting into User: " + address + ", " + email + ", " + role + ", " + password);

            int rowsAffected = preparedStatement.executeUpdate();
            System.out.println("Rows affected in User table: " + rowsAffected);

            // Check if the first insert was successful before proceeding
            if (rowsAffected > 0) {
                return addManagerDetails(schoolName, phone, address, email);
            } else {
                System.out.println("Failed to insert into User table.");
                return false;
            }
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
        String query = "INSERT INTO SchoolManager (SchoolID, SchoolName, Address, PhoneNumber, Email, optionalSubjectsMax, optionalSubjectsMin, subjectPassedReq, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, schoolID);
            preparedStatement.setString(2, schoolName);
            preparedStatement.setString(3, address);
            preparedStatement.setString(4, phone);
            preparedStatement.setString(5, email);
            preparedStatement.setInt(6, 0);
            preparedStatement.setInt(7, 0);
            preparedStatement.setInt(8, 0);
            preparedStatement.setInt(9, status);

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


//    Add Student
    public Boolean addStudentDetails(String SchoolID, String firstname, String surname, String SchoolYear, String email) {
        int merit = 0;
        int demerit = 0;
        int certificate = 0;
        String StudentID = getStudentID(email);
        if (StudentID == null) {
            return false;
        }
        String query = "INSERT INTO Student (StudentID, firstname, surname, SchoolYear, CertificateQualified, Merit, Demerit, SchoolID) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, StudentID);
            preparedStatement.setString(2, firstname);
            preparedStatement.setString(3, surname);
            preparedStatement.setString(4, SchoolYear);
            preparedStatement.setInt(5, certificate);
            preparedStatement.setInt(6, merit);
            preparedStatement.setInt(7, demerit);
            preparedStatement.setString(8, SchoolID);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public String getStudentID(String email) {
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

    public Boolean addStudent(String SchoolID, String firstname, String surname, String address, String email, String password, String SchoolYear) {
        String role = "Student";
        String query = "INSERT INTO User (Address, Email, Role, Password, SchoolID) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, address);
            preparedStatement.setString(2, email);
            preparedStatement.setString(3, role);
            preparedStatement.setString(4, password);
            preparedStatement.setString(5, SchoolID);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0 && addStudentDetails(SchoolID, firstname, surname, SchoolYear, email);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Boolean assignTeacherToSubject(String teacherID, String subjectID, String academicYear) {
        String query = "INSERT INTO TeacherSubject (AcademicYear, TeacherID, SubjectID) VALUES (?, ?, ?)";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, academicYear);
            preparedStatement.setString(2, teacherID);
            preparedStatement.setString(3, subjectID);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0; // true if success
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // false if not
        }
    }

    public Boolean removeTeacherSubjectById(int id) {
        String query = "DELETE FROM TeacherSubject WHERE TeacherSubjectID = ?";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setInt(1, id);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public ArrayList<String> getAllSchoolIds() {
        String query = "SELECT SchoolID FROM SchoolManager";
        ArrayList<String> schoolIds = new ArrayList<>();

        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                schoolIds.add(resultSet.getString("SchoolID"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return schoolIds;
    }
}
