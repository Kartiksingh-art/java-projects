import java.util.Scanner;

public class W_Shape3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int X = sc.nextInt();
        for(int i = 0;i<X;i++){
            for(int j = 0;j<i;j--){
                System.out.println("*");
            }System.out.println();
        }
    }
}