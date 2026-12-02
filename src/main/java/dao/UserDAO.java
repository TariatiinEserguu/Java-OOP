package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.User;
import util.DBManager;

public class UserDAO {
    public User findByNameAndPassword(String name, String password) throws SQLException {
        String sql = "SELECT id, name, password, role FROM users WHERE name = ? AND password = ?";
        try (Connection connection = DBManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setString(2, password);
            try (ResultSet results = statement.executeQuery()) {
                return results.next() ? new User(results.getInt("id"), results.getString("name"),
                        results.getString("password"), results.getString("role")) : null;
            }
        }
    }
}
