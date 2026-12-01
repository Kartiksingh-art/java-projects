import java.util.Scanner;

public class SubsequenceString {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String b = s.substring(0, s.length());
        if(s.equals(b)){
            System.out.print("YES");
        } else {
            System.out.print("NO");
        }
        sc.close();
    }
}
