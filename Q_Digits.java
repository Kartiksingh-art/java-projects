import java.util.Scanner;

public class Q_Digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int lastdigit=0;
        while(a>0){
            int b = sc.nextInt();
            lastdigit=b%10;
            lastdigit = lastdigit/10;
            System.out.println(lastdigit + " ");
           
        }
    }
}
