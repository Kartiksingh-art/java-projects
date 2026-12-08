import java.util.Scanner;
public class D_Positionsinarray {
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

