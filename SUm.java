package java;

import java.util.Scanner;
public class SUm {
    public int[] twoSum(int[] nums, int target) {
        Scanner sc = new Scanner(System.in);
        int B = sc.nextInt();
        int[] a = new int[B];
        int Target = sc.nextInt();

        for (int i = 0; i < B; i++) {
            a[i] = sc.nextInt();
        }for(int j=0;j<a.length;j++){
            for(int x =j+1;x<a.length;x++){
                if(a[j]+a[x] == Target){
                    System.out.println(a[j] + a[x]);
                }
            }
        }
        }
}



