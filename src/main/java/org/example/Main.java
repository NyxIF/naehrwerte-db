package org.example;

import java.sql.SQLException;

public class Main {

    public static void main(String[] args) throws SQLException {
        IO.println("Willkommen");

        try (Datenbank db = new Datenbank()) {
            IO.println("\nNeues Lebensmittel anlegen (Werte pro 100 g):");
            String name = IO.readln("Name: ");
            double kcal = zahlEinlesen("kcal: ");
            double eiweiss = zahlEinlesen("Eiweiß (g): ");
            double fett = zahlEinlesen("Fett (g): ");
            double kohlenhydrate = zahlEinlesen("Kohlenhydrate (g): ");

            db.lebensmittelAnlegen(name, kcal, eiweiss, fett, kohlenhydrate);
            IO.println(name + " wurde angelegt.\n");

            db.alleAnzeigen();
        }
    }

    /** Liest eine Zahl ein; Komma und Punkt sind beide erlaubt (z. B. "0,5" oder "0.5"). */
    private static double zahlEinlesen(String frage) {
        String eingabe = IO.readln(frage);
        return Double.parseDouble(eingabe.replace(',', '.'));
    }
}
