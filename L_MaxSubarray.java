import java.util.Scanner;

public class L_MaxSubarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        for(int i =0;i<N;i++){
            int B = sc.nextInt();
            int[] arr = new int[B];
            for(int j=0;j<B;j++){
                arr[i] = sc.nextInt();
            }
            for(int x =0;x<B;x++){
                for(int y =x;y<B;y++){
                    int max = arr[x];
                    if(arr[y]>max){
                        max = arr[y];
                    }
                    System.out.print(max + " ");
                }
            }
        }System.out.println();
    }
    
}
