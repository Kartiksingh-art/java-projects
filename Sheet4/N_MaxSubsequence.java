import java.util.Scanner;
public class N_MaxSubsequence {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        String b = sc.next();
        int count = 0;
        char lastchar = ' ';
        for(int i =0; i<a;i++){
            char ch = b.charAt(i);
            if(count==0 || ch != lastchar){
                count++;
                lastchar = ch;

            }
        }
        System.out.println(count);


    }
    
}
