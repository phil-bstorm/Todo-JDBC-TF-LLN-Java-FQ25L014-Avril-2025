package be.bstorm.mappers;

import be.bstorm.entities.Todo;
import be.bstorm.entities.User;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class TodoMapper {
    public static Todo toTodo(ResultSet rs) throws SQLException {
        long id = rs.getLong("todo_id");
        long userId = rs.getLong("user_id");
        String title = rs.getString("title");
        boolean completed = rs.getBoolean("completed");
        LocalDate createdAt = rs.getDate("created_at").toLocalDate();

        return new Todo(id, userId, title, completed, createdAt);
    }

    public static Todo toTodoDetailed(ResultSet rs) throws SQLException {
        long id = rs.getLong("todo_id");
        long userId = rs.getLong("user_id");
        String title = rs.getString("title");
        boolean completed = rs.getBoolean("completed");
        LocalDate createdAt = rs.getDate("created_at").toLocalDate();

        // User infos
        String username = rs.getString("user_name");
        LocalDate createdUserAt = rs.getDate("user_created_at").toLocalDate();
        User todoUser = new User(userId, username, "", createdUserAt);

        Todo todo = new Todo(id, userId, title, completed, createdAt);
        todo.setOwner(todoUser);
        return todo;
    }
}
