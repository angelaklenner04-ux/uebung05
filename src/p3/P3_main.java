package p3;

public class P3_main {
    public static void main(String[] args) {

        // 3x3-Matrix deklarieren und initialisieren
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        // (a) Jedes Element +1
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = matrix[i][j] + 1;
            }
        }

        // Matrix nach (a) ausgeben
        System.out.println("Nach (a):");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // (b) Summe aller Elemente
        int summe = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                summe = summe + matrix[i][j];
            }
        }
        System.out.println("Summe der Elemente: " + summe);

        // (c) Matrix drehen (90 Grad im Uhrzeigersinn)
        int[][] gedreht = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                gedreht[j][3 - 1 - i] = matrix[i][j];
            }
        }

        // Gedrehte Matrix ausgeben
        System.out.println("Nach (c):");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(gedreht[i][j] + " ");
            }
            System.out.println();
        }
    }
}