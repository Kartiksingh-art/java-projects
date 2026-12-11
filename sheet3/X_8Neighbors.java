import java.util.Scanner;

public class X_8Neighbors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M  = sc.nextInt();
        int[][] arr = new int[N][M];
        for(int i =0;i<N;i++){
            for(int j=0;j<M;j++){
                arr[N][M]=sc.next().charAt(0);
            }
        int X = sc.nextInt();
        int Y = sc.nextInt();
        X--;
        Y--;
        boolean found = true;
        for (int row = X - 1; row <= X + 1; row++) {
        for (int j = Y - 1; j <= Y + 1; j++) {
            if (i == X && j == Y) {
                continue;
            }if (i >= 0 && i < N && j >= 0 && j < M) {
                if (arr[i][j] != 'x') {
                    found = false;}
                }

            }
        }
         if (found) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }
    }
}
}
