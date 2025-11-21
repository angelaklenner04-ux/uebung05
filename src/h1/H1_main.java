package h1;

public class H1_main {
    public static void main(String[] args) {

        int[] myArray = {4, 6, 7, 19};

        // rückwärts ausgeben
        for (int i = myArray.length - 1; i >= 0; i--) {
            System.out.print(myArray[i] + " ");
        }
    }
}