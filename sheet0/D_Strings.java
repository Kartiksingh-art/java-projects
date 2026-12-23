import java.util.Scanner;

public class D_Strings {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String b = sc.nextLine();
        String c = sc.nextLine();
        System.out.println(b.length() + " " + c.length());
        System.out.println(b + c);
        char firstB = b.charAt(0);
        char firstC = c.charAt(0);
        b = firstC + b.substring(1);
        c = firstB + c.substring(1);
        System.out.println(b + " " + c);

    }
}
// char[] ch1 = b.tocharArray();
// char[] ch2 = c.tocharArray();
// char temp = ch[0];
// ch1[0] = ch2[0];
// ch2[0] = temp;

// a = String.valueof(ch1);
// b = String.valueof(ch2);
//System.out.println(new String(ch1) + " " + new String(ch2));