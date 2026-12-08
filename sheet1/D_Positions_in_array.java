import java.util.Scanner;
public class D_Positions_in_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] A = new int[n];
        for(int i = 0 ;i<n ; i++ ){
            A[i] = sc.nextInt();}
        for(int j = 0 ; j<n ; j++){
            if(A[j]<=10){
            System.out.println("A[" + j +"] = " + A[j]);
        }
    }
}
}
