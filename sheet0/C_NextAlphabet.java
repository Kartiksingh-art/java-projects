import java.util.Scanner;

public class Next {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        char ch = sc.next().charAt(0);

        if (ch == 'z') {
            System.out.println('a');
        } else {
            System.out.println((char)(ch + 1));
        }

        sc.close();
    }
}
