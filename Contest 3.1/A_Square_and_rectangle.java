import java.util.Scanner;

public class A_Square_and_rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int M = sc.nextInt();
        for(int i =0;i<M;i++){
            int x = sc.nextInt();
            int y = sc.nextInt();
            if(x==y){
                System.out.println("Square");
            }else {
                System.out.println("Rectangle");
            }
        }
    }
}
