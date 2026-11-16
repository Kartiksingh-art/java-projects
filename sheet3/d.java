import java.util.Scanner;
public class d {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i =0;i<n;i++){
            int x = sc.nextInt();
            if(x<=10){
                System.out.print("A[" + i "] = " + x);
            }
        }
    }
}