import java.util.Scanner;
public class B_Searching {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Long[] a = new Long[n];
        for(int i=0;i<n;i++){
            a[i] = sc.nextLong();
        }
        int b = sc.nextInt();
        boolean found = false;
        for(int i=0;i<n;i++){
            if(a[i] == b){
                System.out.println(i);
                found = true;
                break;
            }
            
        }
        if(!found){
            System.out.println(-1);
        }
        
}
}