package org.example;
import java.sql.*;


public class Datenbank {

    // SCHRITT 2: Attribute
    // Lege drei private Attribute an:
    //   a) die URL zur Datenbank als String:  "jdbc:sqlite:naehrwerte.db"
    //      -> "jdbc:sqlite:" = benutze den SQLite-Treiber
    private String url = "jdbc:sqlite:naehrwerte.db";
    //      -> "naehrwerte.db" = Dateiname (wird automatisch erstellt, wenn es sie nicht gibt)
    //   b) die Verbindung, Typ: Connection
    private Connection conn;

    //   c) (optional) den SQL-Befehl für die Tabelle als String – oder du schreibst ihn erst in Schritt 4
    // Achtung: Bei Attributen musst du den Typ ausschreiben, "var" geht hier nicht.


    // SCHRITT 3: Konstruktor
    //   a) Schreibe einen Konstruktor:  public Datenbank() ...
    public Datenbank() throws SQLException {

        conn = DriverManager.getConnection(url);
        createTable();
    }
    //   b) Hänge "throws SQLException" an, weil der Verbindungsaufbau schiefgehen kann.
    //   c) Öffne die Verbindung mit DriverManager.getConnection(...) und übergib die URL.
    //   d) Speichere das Ergebnis im Connection-Attribut.
    //   e) Rufe danach die Methode aus Schritt 4 auf, damit die Tabelle sofort angelegt wird.


    // SCHRITT 4: Methode, die die Tabelle anlegt
    //   a) Schreibe eine private Methode, z. B. tabelleAnlegen(), auch mit "throws SQLException".
    private void createTable() throws SQLException {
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
    //
    //   b) Schreibe den SQL-Befehl als String. Grundaufbau:
    //
    //        CREATE TABLE IF NOT EXISTS tabellenname (
    //            spalte1 TYP ZUSATZ,
    //            spalte2 TYP ZUSATZ,
    //            spalte3 TYP ZUSATZ
    //        )
    //
    //      Spalten-Vorschlag für ein Lebensmittel:
    //        id            INTEGER PRIMARY KEY AUTOINCREMENT   -> eindeutige Nummer, zählt selbst hoch
    //        name          TEXT NOT NULL UNIQUE                -> Pflicht, darf nicht doppelt vorkommen
    //        kcal          REAL NOT NULL                       -> REAL = Kommazahl
    //        eiweiss       REAL NOT NULL
    //        fett          REAL NOT NULL
    //        kohlenhydrate REAL NOT NULL
    //
    //      Wichtig:
    //        - "IF NOT EXISTS" verhindert einen Fehler beim zweiten Programmstart.
    //        - Komma zwischen den Spalten, aber KEIN Komma nach der letzten Spalte.
    //        - Tipp: Ein Textblock mit """ am Anfang und Ende macht mehrzeiliges SQL gut lesbar.
    //
    //   c) Hole dir von der Verbindung ein Statement:  verbindung.createStatement()
    //
    //   d) Führe den SQL-String aus:  stmt.execute(...)
    //
    //   e) Schließe das Statement wieder. Am besten mit try-with-resources:
    //        try (Statement stmt = ...) {
    //            ...
    //        }
    //      -> Dann wird es automatisch geschlossen, auch wenn ein Fehler passiert.


    // SCHRITT 5: Verbindung schließen
    //   Schreibe eine öffentliche Methode (z. B. schliessen()), die verbindung.close() aufruft.
    //   Auch hier: "throws SQLException".

}

// SCHRITT 6: Testen in Main.java
//   a) In main() ein Datenbank-Objekt erzeugen:  new Datenbank()
//   b) An main() "throws SQLException" anhängen (und java.sql.SQLException importieren).
//   c) Am Ende die Verbindung mit deiner Methode aus Schritt 5 schließen.
//   d) Programm starten.
//   e) Prüfen: Liegt jetzt "naehrwerte.db" im Projektordner? -> Geschafft!
//      Tabelle ansehen in IntelliJ: rechts "Database" -> "+" -> Data Source -> SQLite
//      -> die Datei naehrwerte.db auswählen -> Tabelle aufklappen.
