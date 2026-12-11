import java.util.Scanner;

public class S_SearchInMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int M = sc.nextInt();
        int N = sc.nextInt();
        int[][] arr = new int[N][M];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int X = sc.nextInt();
        boolean exit = false;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if(arr[i][j] == X){
                    exit = true;
                }else{
                    exit = false;
                }
            }
        }
        if(exit == true){
            System.out.println("will not take number");
        }else{
            System.out.println("will take number");

        }
}
}
