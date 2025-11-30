package h1;

public class H1_main {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4};
        int[] b = {4, 3, 2, 1};
        int[] c = {2, 4, 6};
        int[] d = {6, 4, 9};
        System.out.println(isMirrorArray(a,b));
    }

    public static boolean isMirrorArray(int[] a, int[] b) {
        if (a.length != b.length) return false; // Wenn die Längen ungleich sind, nicht spiegelbildich zueinander
        for (int i = 0; i < a.length; i++) { // Überprüfen, ob a spiegelbildich zu b ist
            if (a[i] != b[b.length - 1 - i]) return false;
        }
        return true; // Alle Werte sind richtig
    }
}

