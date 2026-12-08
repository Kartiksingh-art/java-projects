import java.util.Scanner;
public class G_PalindromeArrays {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int left = 0;
        int right = str.length() - 1;
        boolean ans = true;
        while(left<right){
            if(str.charAt(left) != str.charAt(right)){
                ans = false;
                break;
            }
            left++;
            right--;
        }
        if (ans) {
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }

    }
}
