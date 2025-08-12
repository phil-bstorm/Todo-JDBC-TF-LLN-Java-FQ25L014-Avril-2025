package be.bstorm.repositories.impls;

import be.bstorm.entities.Todo;
import be.bstorm.entities.User;
import be.bstorm.mappers.TodoMapper;
import be.bstorm.mappers.UserMapper;
import be.bstorm.repositories.TodoRepository;
import be.bstorm.utils.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TodoRepositoryImpl implements TodoRepository {
    @Override
    public List<Todo> findAll() throws SQLException {
        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement st = connection.prepareStatement("SELECT t.todo_id, t.user_id, t.title, t.completed, t.created_at, " +
                        "u.username AS user_name, u.created_at AS user_created_at " +
                        "FROM todos t JOIN users u ON t.user_id = u.user_id ");
                ResultSet rs = st.executeQuery();
        ) {
            List<Todo> todos = new ArrayList<Todo>();
            while (rs.next()) {
                Todo u = TodoMapper.toTodoDetailed(rs);
                todos.add(u);
            }
            return todos;
        }
    }

    @Override
    public Optional<Todo> findById(long id) throws SQLException {
        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement st = connection.prepareStatement("SELECT t.todo_id, t.user_id, t.title, t.completed, t.created_at, " +
                        "u.username AS user_name, u.created_at AS user_created_at " +
                        "FROM todos t JOIN users u ON t.user_id = u.user_id " +
                        "WHERE todo_id = ?");
        ) {
            st.setLong(1, id);
            ResultSet rs = st.executeQuery();

            Optional<Todo> u = null;
            if (rs.next()) {
                u = Optional.of(TodoMapper.toTodoDetailed(rs));
            }

            return u;
        }
    }

    @Override
    public Todo save(Todo todo) throws SQLException {
        return null;
    }

    @Override
    public boolean update(Todo todo) throws SQLException {
        return false;
    }

    @Override
    public boolean delete(long id) throws SQLException {
        return false;
    }
}
