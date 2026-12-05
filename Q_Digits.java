import java.util.Scanner;

public class Q_Digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int lastdigit=0;
        for(int i =0;i<a;i++){
            int b = sc.nextInt();
            while(b>0){
            lastdigit=b%10;
            System.out.println(lastdigit + " ");
            b = b/10;
        }System.out.println();
    }
}
}
