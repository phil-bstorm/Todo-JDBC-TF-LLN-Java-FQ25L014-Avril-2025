package be.bstorm;


import be.bstorm.entities.Todo;
import be.bstorm.entities.User;
import be.bstorm.mappers.UserMapper;
import be.bstorm.repositories.TodoRepository;
import be.bstorm.repositories.UserRepository;
import be.bstorm.repositories.impls.TodoRepositoryImpl;
import be.bstorm.repositories.impls.UserRepositoryImpl;
import be.bstorm.utils.ConnectionFactory;

import java.sql.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
//        demoStatement();
//        demoPreparedStatement();

//        getAllUsers();

        UserRepository userRepo = new UserRepositoryImpl();
        TodoRepository todoRepo = new TodoRepositoryImpl();
        try {
            List<User> users = userRepo.findAll();
            for (User user : users){
                System.out.println(user.getUsername());
            }
            System.out.println("=======");
            Optional<User> user = userRepo.findById(42l);
            if(user != null){
                System.out.println(user.get().getUsername());
            }
            System.out.println("=======");

            Scanner scanner = new Scanner(System.in);
            System.out.println("Username:");
            String newUsername = scanner.nextLine();
            System.out.println("Password:");
            String newPassword = scanner.nextLine();
            User nUser = new User(newUsername, newPassword);
            User createdUser = userRepo.save(nUser);
            System.out.println(createdUser.getId() + createdUser.getUsername());

            System.out.println("=======");

            List<Todo> todos = todoRepo.findAll();
            for(Todo todo : todos){
                System.out.println(todo.getTitle() + " " + todo.getOwner().getUsername());
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void demoStatement() {
        try {
            Connection connection = ConnectionFactory.getConnection();
            ;
            System.out.println("connection réussie");

            String username = "alice";
            // 😈 exemple d'injection SQL pour drop la table todos (NE PAS FAIRE EN PRODUCTION) 😈
            String maliciousUsername = "alice'; DROP TABLE todos; --";

            try {
                String sqlSelect = "SELECT * FROM users WHERE username = '" + username + "'";
                System.out.println(sqlSelect);

                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(sqlSelect);
                if (resultSet.next()) {
                    long id = resultSet.getLong("user_id");
                    String password = resultSet.getString("password");
                    System.out.println("Id de mon user:" + id + " " + password);
                }
            } catch (SQLException erorr) {
                System.out.println("Probleme dans la query:" + erorr.getMessage());
            }

        } catch (SQLException erorr) {
            System.out.println("Probleme de connection:" + erorr.getMessage());
        }
    }

    public static void demoPreparedStatement() {
        try {
            Connection connection = ConnectionFactory.getConnection();
            System.out.println("connection réussie");

            String username = "alice";
            // 😈 exemple d'injection SQL pour drop la table todos (NE PAS FAIRE EN PRODUCTION) 😈
            String maliciousUsername = "alice'; DROP TABLE todos; --";

            try {
                String sqlSelect = "SELECT * FROM users WHERE username = ?";
                System.out.println(sqlSelect);

                PreparedStatement statement = connection.prepareStatement(sqlSelect);
                statement.setString(1, username); // echapement de caracter

                ResultSet resultSet = statement.executeQuery();
                if (resultSet.next()) {
//                    Long id = resultSet.getLong("user_id");
//                    String username2 = resultSet.getString("username");
//                    String password = resultSet.getString("password");
//                    LocalDate createdAt = resultSet.getDate("created_at").toLocalDate();
//                    User u = new User(id, username2, password, createdAt);
                    User u = UserMapper.toUser(resultSet);
                    System.out.println("id: " + u.getId()+ " " + u.getUsername() + " " + u.getCreatedAt());
                } else {
                    System.out.println("User not found");
                }
            } catch (SQLException erorr) {
                System.out.println("Probleme dans la query:" + erorr.getMessage());
            }

        } catch (SQLException erorr) {
            System.out.println("Probleme de connection:" + erorr.getMessage());
        }
    }

    public static void getAllUsers() {
        // try with resources
        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement st = connection.prepareStatement("SELECT * FROM users");
                ResultSet rs = st.executeQuery();
        ) {
            while (rs.next()) {
//                Long id = rs.getLong("user_id");
//                String username = rs.getString("username");
//                String password = rs.getString("password");
//                LocalDate createdAt = rs.getDate("created_at").toLocalDate();
//                User u = new User(id, username, password, createdAt);
                User u = UserMapper.toUser(rs);

                System.out.println("id: " + u.getId()+ " " + u.getUsername() + " " + u.getCreatedAt());
            }

            System.out.println("connection réussie");
        } catch (SQLException erorr) {
            System.out.println("Probleme de connection:" + erorr.getMessage());
        }
    }
}
