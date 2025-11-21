package h3;

public class H3_main {
    public static void main(String[] args) {

        // zweidimensionales Array: 2 Zeilen, 15 Spalten
        int[][] einheiten = {
            {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1},
            {0,     0,     0,     0,    0,    0,    0,   0,   0,  0,  0,  0, 0, 0, 0}
        };

        int input = 6279;

        // alle Felder der 1. Zeile von links nach rechts durch gehen
        for (int i = 0; i < einheiten[0].length; i++) {

            // Berechnen, wie oft der Schein/Münze reinpasst
            int anzahl = input / einheiten[0][i];

            // Speichern das Ergebnis in der 2. Zeile
            einheiten[1][i] = anzahl;

            // Zieht den Betrag ab
            input = input - anzahl * einheiten[0][i];
        }

        // Ausgabe
        for (int i = 0; i < einheiten[1].length; i++) {
            System.out.print(einheiten[1][i] + " ");
        }
    }
}