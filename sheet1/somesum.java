public class somesum {
    public static void main(String[] args) {
        int sum = 0;
        int n = 20; // or however you want to define n
        for (int i = 1; i <= n; i++) {
            for(int j = 1; j <=2 && j>=5 ; j++) {
                 sum += i;
                System.out.print(sum);
               
            }
        }
    }
}
