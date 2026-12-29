import java.util.Arrays;
import java.util.Scanner;

public class A_K_divisible_Sum {
     ```java
import java.util.Scanner;

public class A_K_divisible_Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            long n = sc.nextLong();
            long k = sc.nextLong();

            long ans = (n + k - 1) / k;

            if (ans == 1) {
                System.out.println(1);
            } else {
                System.out.println((k + n - 1) / n);
            }
        }

        sc.close();
    }
}
```
    }
    }