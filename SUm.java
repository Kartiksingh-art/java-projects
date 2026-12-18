package java;

import java.util.Scanner;
public class SUm {
    public int[] twoSum(int[] nums, int target) {
        Scanner sc = new Scanner(System.in);
        int B = sc.nextInt();
        int[] a = new int[B];

        for (int i = 0; i < B; i++) {
            a[i] = sc.nextInt();
            int Target = sc.next();
        }
        for(int j=0;j<a.length;j++){
            for(int x =1;x<a.length;x++){
                if(a[i]+a[j] == Target){
                    System.out.println(a[i] + a[j]);
                }
            }
        }
        }
}
}


