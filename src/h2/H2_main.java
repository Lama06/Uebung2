package h2;

public class H2_main {
    public static void main(String[] args) {
        int i = 0;
        int j = 0;
        int k = 0;
        // i, j, k sind paarweise verschieden

        int min = 0;
        int max = 0;

        if (i < j && i < k) {
            min = i;
        }
        if (j < i && j < k) {
            min = j;
        }
        if (k < i && k < j) {
            min = k;
        }

        if (k < i && j < i) {
            max = i;
        }
        if (i < j && k < j) {
            max = j;
        }
        if (i < k && j < k) {
            max = k;
        }
    }
}
