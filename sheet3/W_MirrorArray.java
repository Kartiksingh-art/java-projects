import java.util.Scanner;

public class W_MirrorArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int[][] arr = new int[N][M];
        for(int i = 0; i<N;i++){
            for(int j=0;j<N;j++){
                arr[i][j]= sc.nextInt();
            }
        }for(int x =N-1 ; x>=0;x--){
            for(int y =M-1;y>=0;y--){
            System.out.print(arr[x][y] + " ");
            System.out.println();
        }
       
    }
    }
}
