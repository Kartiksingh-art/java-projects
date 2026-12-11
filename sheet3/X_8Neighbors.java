
import java.util.Scanner;

public class X_8Neighbors {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int M = sc.nextInt();

        char[][] arr = new char[N][M];

        for (int i = 0; i < N; i++) {
            String s = sc.next();

            for (int j = 0; j < M; j++) {
                arr[i][j] = s.charAt(j);
            }
        }

        int X = sc.nextInt();
        int Y = sc.nextInt();

        X--;
        Y--;

        boolean found = true;

        for (int row = X - 1; row <= X + 1; row++) {
            for (int j = Y - 1; j <= Y + 1; j++) {

                if (row == X && j == Y) {
                    continue;
                }

                if (row >= 0 && row < N && j >= 0 && j < M) {
                    if (arr[row][j] != 'x') {
                        found = false;
                    }
                }
            }
        }

        if (found) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }

        sc.close();
    }
}
