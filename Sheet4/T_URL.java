import java.util.Scanner;

public class T_URL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String S = sc.nextLine();
        int start = S.indexOf('?');
        String params = S.substring(start + 1);
        String[] arr = params.split("&");
        for(int i = 0; i < arr.length; i++){
            String[] part = arr[i].split("=");
            System.out.println(part[0] + ": " + part[1]);
        }

    }
}