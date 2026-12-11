import java.util.Scanner;

public class T_Matrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[][] arr = new int[N][N];
        int sum1 = 0;
        int sum2 = 0;
        for(int i=0;i<N;i++){
            for(int j=0;j<N;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        for(int x = 0;x<N-1;x++){
            sum1 += arr[x][x];
        }for(int y =0;y<N-1;y++){
            sum2 += arr[y][N - 1 - y];
        }
        int ans = Math.abs(sum1 - sum2);
        System.out.println(ans);
    }
}
