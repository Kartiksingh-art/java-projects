import java.util.Scanner;

public class Q_reverseword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String N = sc.nextLine();
        char[] arr= N.toCharArray();
        int startp=0;
        for(int i =0;i<=arr.length;i++){
            if(i==arr.length || arr[i] == ' '){
            int left = startp;
            int right =i -1;
            while (left<right) {
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
                
            }
            startp = i+1;
        }
    }
    System.out.println(new String(arr));
}
}
