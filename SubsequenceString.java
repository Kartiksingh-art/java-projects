import java.util.Scanner;

public class SubsequenceString {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String b = s.subSequence(0, s.length());
    }
}
