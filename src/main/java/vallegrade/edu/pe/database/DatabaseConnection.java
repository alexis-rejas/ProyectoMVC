package vallegrade.edu.pe.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
private static final String URL = "jdbc:mysql://localhost:3306/sumak_mikuy";
    private static final String USER = "root";
    private static final String PASSWORD = "feliperejas123";

    public static Connection getConnection() throws SQLException {
    Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
    conn.setAutoCommit(true); // 🔥 asegura que los cambios se confirmen automáticamente
    return conn;
}

}