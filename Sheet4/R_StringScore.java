import java.util.Scanner;
public class R_StringScore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        String S = sc.next();

        char[] A = S.toCharArray();
        int[] next = new int[N];

        for (int j = 0; j < N; j++) {
            next[j] = j + 1;
        }

        next[N - 1] = -1;

        long Score = 0;
        int current = 0;
        int last = N - 1;

        while (current != -1) {

            char ch = A[current];

            if (ch == 'V') {
                Score += 5;

            } else if (ch == 'W') {
                Score += 2;

            } else if (ch == 'X') {

                int remove = next[current];

                if (remove != -1) {
                    next[current] = next[remove];

                    if (remove == last) {
                        last = current;
                    }
                }

            } else if (ch == 'Y') {

                int move = next[current];

                if (move != -1 && move != last) {
                    next[current] = next[move];
                    next[last] = move;
                    next[move] = -1;
                    last = move;
                }

            } else if (ch == 'Z') {

                int remove = next[current];

                if (remove != -1) {

                    if (A[remove] == 'V') {
                        Score /= 5;

                    } else if (A[remove] == 'W') {
                        Score /= 2;

                    } else {
                        remove = -1;
                    }

                    if (remove != -1) {
                        next[current] = next[remove];

                        if (remove == last) {
                            last = current;
                        }
                    }
                }
            }

            current = next[current];
            
        }
        System.out.println("Current: " + current + " Score: " + Score);
        System.out.println(Score);
        sc.close();
    }
}
