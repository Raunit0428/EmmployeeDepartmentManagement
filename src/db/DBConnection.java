package db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url= "database_url";
            String username= "database_username";
            String password= "database_password";
            con= DriverManager.getConnection("database_url", "username", "password");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}