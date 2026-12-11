import java.util.Scanner;

public class L_Max_Subarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        for(int i =0;i<N;i++){
            int B = sc.nextInt();
            int[] arr = new int[B];
            for(int j=0;j<B;j++){
                arr[j] = sc.nextInt();
            }
            for(int x =0;x<B;x++){
                 int max = arr[x];
                for(int y =x;y<B;y++){
                    if(arr[y]>max){
                        max = arr[y];
                    }
                    System.out.print(max + " ");
                }
            }
            System.out.println();
        }
    }
    
}
