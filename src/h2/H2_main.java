package h2;

public class H2_main {
    public static void main(String[] args) {

        int n = 2999;          // die Zahl
        int digits = 0;        // Anzahl der Ziffern
        int[] a = new int[9];  // Array mit 9 Zellen, alle 0

        // 1. Anzahl der Ziffern bestimmen
        int temp = n;
        while (temp > 0) {
            digits++;
            temp = temp / 10;
        }

        // 2. Ziffern von rechts nach links ins Array schreiben
        for (int i = 0; i < digits; i++) {
            a[8 - i] = n % 10;   // letzte Ziffer ins Array
            n = n / 10;          // letzte Ziffer entfernen
        }

        // 3. Ausgabe
        for (int i = 0; i < 9; i++) {
            System.out.print(a[i] + " ");
        }
    }
}