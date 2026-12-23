import java.util.Scanner;

public class F_Way_Too_Long_Words {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i = 0;i<t;i++){
            String s = sc.next();
            if(s.length()>10){
                char first = s.charAt(0);
                char last = s.charAt(s.length()-1);
                int count = s.length()-2;
                System.out.println(first+""+count+last);
            }else{
                System.out.println(s);
            }
        }

    }
}
