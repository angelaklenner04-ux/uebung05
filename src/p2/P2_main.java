package p2;

public class P2_main {

    public static void main(String[] args) {
        
    	int[] numbers = {1, 6, 3, 6, 5};  //Array 
        int max;                          // zwei Variablen an
        int minIndex;

        max = numbers[0];     // Start: wir nehmen erst mal das 1. Element als Maximum
        minIndex = 0;         // und merken uns seinen Index (0)

        for (int i = 1; i < numbers.length; i++) {   // Schleife durch das Array, ab Index 1
            if (numbers[i] > max) {                  // wenn wir ein größeres Element finden
                max = numbers[i];                    // neues Maximum merken
                minIndex = i;                        // und den passenden Index
            }
        }

        System.out.println("Maximaler wert ist " + max +
                           " und dessen kleinster index ist " + minIndex);
    }
}