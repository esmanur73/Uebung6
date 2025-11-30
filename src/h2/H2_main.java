package h2;

public class H2_main {
    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 4};
        int[] c = {1, 3, 2};
        int[] d = {1, 2};
        int[] e = {1, 2, 3};
        System.out.println(compareArrays(e, a));
    }

    public static boolean compareArrays(int[] a, int[] b) {
        if (a.length != b.length) return false; // Wenn die Längen ungleich sind, falsch
        for (int i = 0; i < a.length; i++) { // Überprüfen, ob a gleich zu b ist
            if (a[i] != b[i]) return false;
        }
        return true; // Alle Werte sind richtig
    }
}
