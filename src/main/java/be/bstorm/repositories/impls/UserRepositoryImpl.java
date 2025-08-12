package be.bstorm.repositories.impls;

import be.bstorm.entities.User;
import be.bstorm.mappers.UserMapper;
import be.bstorm.repositories.UserRepository;
import be.bstorm.utils.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepositoryImpl implements UserRepository {
    @Override
    public List<User> findAll() throws SQLException {
        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement st = connection.prepareStatement("SELECT * FROM users");
                ResultSet rs = st.executeQuery();
        ) {
            List<User> users = new ArrayList<User>();
            while (rs.next()) {
                User u = UserMapper.toUser(rs);
                users.add(u);
            }
            return users;
        }
    }

    @Override
    public Optional<User> findById(Long id) throws SQLException {
        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement st = connection.prepareStatement("SELECT * FROM users WHERE user_id = ?");
        ) {
            st.setLong(1, id);
            ResultSet rs = st.executeQuery();

            Optional<User> u = null;
            if (rs.next()) {
                u = Optional.of(UserMapper.toUser(rs));
            }

            return u;
        }
    }

    @Override
    public User save(User user) throws SQLException {
        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement st = connection.prepareStatement("INSERT INTO users (username, password) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS);
        ) {
            st.setString(1, user.getUsername());
            st.setString(2, user.getPassword());
            st.executeUpdate();

            ResultSet rs = st.getGeneratedKeys();
            rs.next();
            user.setId(rs.getLong(1));
            return user;
        }
    }

    @Override
    public boolean update(User user) throws SQLException {
        return false;
    }

    @Override
    public boolean delete(Long id) throws SQLException {
        return false;
    }
}
