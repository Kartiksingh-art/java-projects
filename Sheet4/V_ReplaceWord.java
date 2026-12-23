import java.util.Scanner;
public class V_ReplaceWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String S = sc.nextLine();
        String ans = " ";
        for(int i =0;i<S.length();i++){
            if(i + 5 <= S.length() && S.substring(i, i+5).equals("EGYPT")){
                ans += " ";
                i += 4;
            }else {
                 ans += S.charAt(i);
            }
        }
        System.out.println(ans);
        }
    }