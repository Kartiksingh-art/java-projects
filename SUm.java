package java;

import java.util.Scanner;

public class SUm {
    public int[] twoSum(int[] nums, int target) {
        Scanner sc = new Scanner(System.in);
        int B = sc.nextInt();
        int[] a = new int[B];

        for (int i = 0; i < B; i++) {
            a[i] = sc.nextInt();
        }

        int Target = sc.nextInt();

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] + a[j] == Target) {
                    return new int[]{i, j};
                }
            }
        }

        return new int[]{-1, -1};
    }
}


