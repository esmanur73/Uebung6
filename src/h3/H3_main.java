package h3;

public class H3_main {
    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 4};
        int[] c = {1, 3, 2};
        int[] d = {1, 2};
        int[] e = {1, 2, 3};
        int[] f = {1, 1, 2};
        System.out.println(compareArraysVal(a, d));
    }

    public static boolean compareArraysVal(int[] a, int[] b) {
        if (a.length != b.length) return false; // Wenn die Längen ungleich sind, falsch

        int [] copyA = a.clone(); // Die Arrays kopieren und sotieren, um vergleichen zu können
        int [] copyB = b.clone();
        java.util.Arrays.sort(copyA);
        java.util.Arrays.sort(copyB);

        for (int i = 0; i < copyA.length; i++) { // // Überprüfen, ob Kopie A gleich zu Kopie B ist
            if (copyA[i] != copyB[i]) return false;
        }
        return true; // Alle Werte sind richtig
    }
}
