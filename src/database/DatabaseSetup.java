package database;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseSetup {
    public static void main(String[] args) {
        // Membuat tabel untuk menyimpan data cuaca atau favorit
        String sqlRiwayat = "CREATE TABLE IF NOT EXISTS weather_history (" +
                     "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                     "kota TEXT NOT NULL," +
                     "kondisi TEXT," +
                     "suhu REAL," +
                     "angin REAL," +
                     "kelembapan REAL," +
                     "waktu TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                     ");";
        
        
        String sqlKota = "CREATE TABLE IF NOT EXISTS favorite_city (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                         "nama_kota TEXT NOT NULL UNIQUE" +
                         ");";
        
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
            
            stmt.execute(sqlRiwayat);
            stmt.execute(sqlKota);
            System.out.println("Tabel 'Riwayat Cuaca' berhasil dibuat atau sudah ada.");
            System.out.println("Tabel 'Kota Favorit' berhasil dibuat atau sudah ada.");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
