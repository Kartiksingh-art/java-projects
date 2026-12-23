import java.util.Scanner;
public class M_SubsequenceString {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String b = "hello";
        int j = 0;
        for(int i=0;i < s.length();i++){
            if(j<b.length() && s.charAt(i)==b.charAt(j)){
                j++;
            }

        }
        if(j==b.length()){
            System.out.println("YES");
        }else{
            System.out.println("NO");
       }
    }
}
