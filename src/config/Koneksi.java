package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {

    private static Connection conn;

    public static Connection getConnection() {
        try {

            String url = "jdbc:mysql://localhost:3306/db_math_challenge";
            String user = "root";
            String password = "";

            DriverManager.registerDriver(new com.mysql.jdbc.Driver());

            conn = DriverManager.getConnection(url, user, password);

            System.out.println("Koneksi Berhasil");

        } catch (SQLException e) {

            System.out.println("Koneksi Gagal : " + e.getMessage());

        }

        return conn;
    }
}