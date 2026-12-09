import java.util.Scanner;

public class R_StringScore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int Score =0;
        for(int i = 0;i<N;i++){
            String S = sc.next();
            for(int j=0;j<S.length();j++){
                char ch = S.charAt(j);
                if(ch=='V'){
                    Score = Score + 5;
                }else if(ch =='Z'){
                    Score = Score/2;
                }else if(ch=='W'){
                    Score = Score + 2;
                }

            }

        }
        System.out.println(Score);
    }
}
