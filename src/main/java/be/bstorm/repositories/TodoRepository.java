package be.bstorm.repositories;

import be.bstorm.entities.Todo;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

// CRUD (Create, Read, Update, Delete)
public interface TodoRepository {
    List<Todo> findAll() throws SQLException;
    Optional<Todo> findById(long id) throws SQLException;
    Todo save(Todo todo) throws SQLException;
    boolean update(Todo todo) throws SQLException;
    boolean delete(long id) throws SQLException;
}
