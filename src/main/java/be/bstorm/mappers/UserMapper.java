package be.bstorm.mappers;

import be.bstorm.entities.User;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class UserMapper {
    // conversion ResultSet => object User
    public static User toUser(ResultSet rs) throws SQLException {
        Long id = rs.getLong("user_id");
        String username = rs.getString("username");
        String password = rs.getString("password");
        LocalDate createdAt = rs.getDate("created_at").toLocalDate();
        User u = new User(id, username, password, createdAt);

        return u;
    }
}
