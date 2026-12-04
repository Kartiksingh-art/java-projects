import java.util.Scanner;
public class m_luckynumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        boolean found =false;
         for(int i = x ; i<=y ; i++){
            int n = i ;
            boolean l = true;
            if(n<=0){
                l = false;
            }
            while(n>0){
                int d =n%10;
                if(d!= 4 && d!= 7){
                    l = false;
                    break;
                }
                n = n/10;
            }
         if(l){
            System.out.print(i + " ");
            found = true;
         }}
         if(!found){
            System.out.println("-1");
         
         }
        
    }
}

