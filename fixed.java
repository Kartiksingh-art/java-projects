package sheet2;
import java.util.Scanner;
public class fixed {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        while(true){
            int n = sc.nextInt();
            if (n==1999){
                System.out.println("Correct");
                break;
            }
        }
        System.out.println("Wrong");
    }
}
