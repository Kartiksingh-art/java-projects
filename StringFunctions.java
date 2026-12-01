import java.util.Scanner;
import java.util.Arrays;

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
            else if(a.equals("front")){
                System.out.println(s.charAt(0));
            }
            else if(a.equals("back")){
                System.out.println(s.charAt(s.length()-1));
            }
            
            else if(a.equals("sort")){
                int left = sc.nextInt();
                int right = sc.nextInt();
                if(left>right){
                    int temp =left;
                    left = right;
                    right=temp;
                }
                char[] arr = s.toCharArray();
                Arrays.sort(arr,left-1,right);
                s = new String(arr);
            }
            else if(a.equals("reverse")){
                int left = sc.nextInt();
                int right = sc.nextInt();
                if(left>right){
                    int temp =left;
                    left = right;
                    right=temp;
                }
                char[] arr = s.toCharArray();
                int l = left-1;
                int r = right -1;
                while (l<r) {
                    char temp = arr[l];
                    arr[l] = arr[r];
                    arr[r] = temp;
                    l++;
                    r--;
                }
                s = new String(arr);
            }
            else if(a.equals("substr")){
                int left = sc.nextInt();
                int right = sc.nextInt();
                 if(left>right){
                    int temp =left;
                    left = right;
                    right=temp;
                }
                System.out.println(s.substring(left-1, right));
            }
            else if(a.equals("push_back")){
                char x = sc.next().charAt(0);
                s = s + x;
            }
            else if (a.equals("print")){
                int m = sc.nextInt();
                System.out.print(s.charAt(m-1));
            }

        }
        
        
    }
}