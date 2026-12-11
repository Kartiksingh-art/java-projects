import java.util.Scanner;

public class U_IsBasubsequenceofA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int[] arr = new int[N];
        int [] s = new int[M];
        for(int i =0;i<N;i++){
            arr[i] = sc.nextInt();
        }
        for(int j =0;j<N;j++){
            arr[j] = sc.nextInt();
        }
        int x = 0;
        int u = 0;
        while(x < N && u < M){
            if(arr[x] == s[u]){
                u++;
            }
            x++;
        }if(u==M){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
    }
    
}
