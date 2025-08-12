package be.bstorm.repositories;

import be.bstorm.entities.User;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

// CRUD (Create, Read, Update, Delete)
public interface UserRepository {
    List<User> findAll() throws SQLException;
    Optional<User> findById(Long id) throws SQLException;
    User save(User user) throws SQLException;
    boolean update(User user) throws SQLException;
    boolean delete(Long id) throws SQLException;
}
