import java.util.Arrays;
import java.util.Scanner;

public class sortstring3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Long x = sc.nextLong();
        for(int i =0;i<x;i++){
            String s = sc.next();
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            s = new String(arr);
            System.out.print(s);
        }
       
    }
}
