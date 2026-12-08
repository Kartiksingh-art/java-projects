import java.util.Scanner;
public class C_replacement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i = 0 ; i<n ; i++){
            a[i] = sc.nextInt();
        }
        for(int j=0;j<n;j++){
            if(a[j]<0){
                a[j] = 2;
            }else if(a[j]>0){
                a[j] = 1;
            }else{
                a[j] = 0;
            }
        }
        for(int x = 0;x<n;x++){
            System.out.print(a[x]+" ");
        }
            
    }
}

