import java.util.Scanner;

public class sheet3cc {
    public static void main(System[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        while(true){
            int n = sc.nextInt();
            if(n >= 1 && n <= 10){
                System.out.println("1");

            }
            else if(n >= -10 && n <= -1){
                System.out.println("2");
            }
        }

    }
    
}
