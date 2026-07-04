/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    private static Connection mysqlconfig;

    public static Connection configDB() throws SQLException {
        try {
            // Konfigurasi koneksi database
            String url = "jdbc:mysql://localhost:3306/db_game"; // Nama database disesuaikan
            String user = "root"; // Username default
            String pass = ""; // Password default (kosong)
            
            // Register driver dan buat koneksi
            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
            mysqlconfig = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.err.println("Koneksi gagal: " + e.getMessage());
        }
        return mysqlconfig;
    }
}
