import java.util.Scanner;

public class StringFunctions {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int q = sc.nextInt();
        String s = sc.next();
        while(q-->0){
            String a = sc.next();
            if(a.equals("pop_back")){
                s = s.substring(0,s.length()-1);
            }
            else if(a.equals("back")){
                System.out.println(s.charAt(s.length()-1));
            }
            else if(a.equals("front")){
                System.out.println(s.charAt(0));
            }
            else if(a.equals("sort")){
                System.out.println();
                
            }
        }
        
        
    }
}
