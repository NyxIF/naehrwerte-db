package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Datenbank implements AutoCloseable {

    private static final String URL = "jdbc:sqlite:naehrwerte.db";

    private final Connection conn;

    public Datenbank() throws SQLException {
        conn = DriverManager.getConnection(URL);
        tabelleAnlegen();
    }

    private void tabelleAnlegen() throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS lebensmittel (
                    id            INTEGER PRIMARY KEY AUTOINCREMENT,
                    name          TEXT NOT NULL UNIQUE,
                    kcal          REAL NOT NULL,
                    eiweiss       REAL NOT NULL,
                    fett          REAL NOT NULL,
                    kohlenhydrate REAL NOT NULL
                )
                """;

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

    public void lebensmittelAnlegen(String name, double kcal, double eiweiss,
                                    double fett, double kohlenhydrate) throws SQLException {
        String sql = """
                INSERT INTO lebensmittel (name, kcal, eiweiss, fett, kohlenhydrate)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setDouble(2, kcal);
            ps.setDouble(3, eiweiss);
            ps.setDouble(4, fett);
            ps.setDouble(5, kohlenhydrate);
            ps.executeUpdate();
        }
    }

    public void alleAnzeigen() throws SQLException {
        String sql = "SELECT * FROM lebensmittel ORDER BY id";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                IO.println(String.format(
                        "%3d  %-15s %6.1f kcal | Eiweiß %5.1f g | Fett %5.1f g | KH %5.1f g",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("kcal"),
                        rs.getDouble("eiweiss"),
                        rs.getDouble("fett"),
                        rs.getDouble("kohlenhydrate")));
            }
        }
    }

    @Override
    public void close() throws SQLException {
        conn.close();
    }
}
