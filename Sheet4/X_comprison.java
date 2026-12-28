import java.util.Scanner;
public class X_comprison {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int n = s.length();

        if (n == 1) {
            System.out.println(s);
            return;
        }

        int[] left = new int[26];
        int[] right = new int[26];

        for (int i = 0; i < n; i++) {
            right[s.charAt(i) - 'a']++;
        }

        String best = null;

        // split after index i, so both parts are non-empty
        for (int i = 0; i < n - 1; i++) {
            int c = s.charAt(i) - 'a';
            left[c]++;
            right[c]--;

            char[] arr = new char[n];
            int pos = 0;

            for (int j = 0; j < 26; j++) {
                for (int k = 0; k < left[j]; k++) {
                    arr[pos++] = (char) ('a' + j);
                }
            }
            for (int j = 0; j < 26; j++) {
                for (int k = 0; k < right[j]; k++) {
                    arr[pos++] = (char) ('a' + j);
                }
            }

            String current = new String(arr);
            if (best == null || current.compareTo(best) < 0) {
                best = current;
            }
        }

        System.out.println(best);
    }
}
