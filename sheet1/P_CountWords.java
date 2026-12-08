import java.util.Scanner;

public class P_CountWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String N = sc.nextLine();
        int count =0;
        boolean word = false;
        for(int i = 0;i<N.length();i++){
            char ch = N.charAt(i);
            boolean isword = (ch>='a' && ch <='z' || ch>='A' && ch<='Z');
            if(isword){
                if(!word){
                    count++;
                    word = true;
                }
            }else{
                word = false;
            }
        }
        System.out.println(count);
    }
}
