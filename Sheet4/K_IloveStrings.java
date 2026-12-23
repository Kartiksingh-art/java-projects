import java.util.Scanner;

public class K_IloveStrings {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i =0;i<t;i++){
            String s1 = sc.next();
            String T1 = sc.next();
            int  n = Math.max(s1.length(), T1.length());
            char[] ans = new char[s1.length()+T1.length()];
            int x = 0;
            for(int j=0;j<n;j++){
                if(j<s1.length()){
                    ans[x++]=s1.charAt(j);
                }
                if(j<T1.length()){
                    ans[x++]=T1.charAt(j);
                }
            }
            System.out.println(ans);


        }
    
    }
}