import java.util.Scanner;

public class Q_ReverseWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String N = sc.nextLine();
        for(int i =0;i<N.length();i++){
            for(int j=0;j<i;j++){
            char[] arr = N.toCharArray();
                    char temp = arr[j];
                    arr[j] = arr[i];
                    arr[i] = temp;
                    N = new String(arr);
        }
    }
        System.out.println(N);
    }
}
