package repos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class UserRepo extends BaseRepo {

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

    public String getRole(String userID) {
        String query = "SELECT Role FROM User WHERE UserID = " + userID;
        return executeQuery(query, "Role");
    }

    public String getAddress(String userID) {
        String query = "SELECT Address FROM User WHERE UserID = " + userID;
        return executeQuery(query, "Address");
    }

    public String getEmail(String userID) {
        String query = "SELECT Email FROM User WHERE UserID = " + userID;
        return executeQuery(query, "Email");
    }

    public String getSchoolID(String userID) {
        String query = "SELECT SchoolID FROM User WHERE UserID = " + userID;
        return executeQuery(query, "SchoolID");
    }

    public Boolean updatePassword(String userID, String pass) {
        String query = "UPDATE User SET Password = ?  WHERE UserID = ?";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, pass);
            preparedStatement.setString(2, userID);
            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Boolean resetPassword(String userID) {
        String query = "UPDATE User SET Password = ? WHERE UserID = ?";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, "password");
            preparedStatement.setString(2, userID);
            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void addPasswordResetRequest(String userID, String account_type, String schoolID) {
        String query = "INSERT INTO PasswordResetRequest (user_id, school_id, account_type) VALUES (?, ?, ?)";

        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, userID);
            preparedStatement.setString(2, schoolID);
            preparedStatement.setString(3, account_type);

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Boolean removePasswordResetRequest(String userID, String schoolID) {
        String query = "DELETE FROM PasswordResetRequest WHERE user_id = ? AND school_id = ?";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, userID);
            preparedStatement.setString(2, schoolID);
            int rowsDeleted = preparedStatement.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public ArrayList<String> getPasswordResetRequests(String school_id, String account_type) {
        ArrayList<String> listOfIds = new ArrayList<>();
        String query = "SELECT * FROM PasswordResetRequest WHERE school_id = ? AND account_type = ?";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, school_id);
            preparedStatement.setString(2, account_type);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    listOfIds.add(resultSet.getString("user_id"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return listOfIds;
    }



}