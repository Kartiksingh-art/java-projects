 import java.util.*;

public class S_Max_split {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int balance = 0;
        int start = 0;

        ArrayList<String> result = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == 'L') {
                balance++;
            } else {
                balance--;
            }

            if (balance == 0) {
                result.add(s.substring(start, i + 1));
                start = i + 1;
            }
        }

        System.out.println(result.size());

        for (String str : result) {
            System.out.println(str);
        }
    }
} 
