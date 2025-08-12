package be.bstorm;


import be.bstorm.utils.ConnectionFactory;

import java.sql.*;

public class Main {


    public static void main(String[] args){
//        demoStatement();
        demoPreparedStatement();
    }

    public static void demoStatement() {
        try {
            Connection connection = ConnectionFactory.getConnection();;
            System.out.println("connection réussie");

            String username = "alice";
            // 😈 exemple d'injection SQL pour drop la table todos (NE PAS FAIRE EN PRODUCTION) 😈
            String maliciousUsername = "alice'; DROP TABLE todos; --";

            try {
                String sqlSelect = "SELECT * FROM users WHERE username = '"+ username+"'";
                System.out.println(sqlSelect);

                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(sqlSelect);
                if(resultSet.next()){
                    long id = resultSet.getLong("user_id");
                    String password = resultSet.getString("password");
                    System.out.println("Id de mon user:" + id + " " + password);
                }
            }catch (SQLException erorr){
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
                statement.setString(1, maliciousUsername); // echapement de caracter

                ResultSet resultSet = statement.executeQuery();
                if(resultSet.next()){
                    long id = resultSet.getLong("user_id");
                    String password = resultSet.getString("password");
                    System.out.println("Id de mon user:" + id + " " + password);
                }else {
                    System.out.println("User not found");
                }
            }catch (SQLException erorr){
                System.out.println("Probleme dans la query:" + erorr.getMessage());
            }

        } catch (SQLException erorr) {
            System.out.println("Probleme de connection:" + erorr.getMessage());
        }
    }
}
