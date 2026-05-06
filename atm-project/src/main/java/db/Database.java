package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class Database {
    private static final String URL = "jdbc:sqlite:atm.db";

    private Database() {
    }

    public static Connection connect() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new SQLException("SQLite JDBC driver not found", e);
        }
        return DriverManager.getConnection(URL);
    }

    public static void init() {
        String users = "CREATE TABLE IF NOT EXISTS users("
                + "id INTEGER PRIMARY KEY,"
                + "username TEXT,"
                + "password TEXT,"
                + "pin TEXT,"
                + "balance REAL DEFAULT 0)";
        String logs = "CREATE TABLE IF NOT EXISTS logs("
                + "id INTEGER PRIMARY KEY,"
                + "user_id INTEGER,"
                + "action TEXT,"
                + "amount REAL,"
                + "time TEXT)";
        try (Connection c = connect(); Statement s = c.createStatement()) {
            s.execute(users);
            s.execute(logs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
