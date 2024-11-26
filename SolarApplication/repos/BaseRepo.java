package repos;

import db.DbConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BaseRepo {
    protected static Connection mysqlConn = DbConnect.getMysqlConnection();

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

    public boolean executeChangeQuery(String query) {
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
