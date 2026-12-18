package java;

import java.util.Scanner;
public class SUm {
    public int[] twoSum(int[] nums, int target) {
        Scanner sc = new Scanner(System.in);
        int B = sc.nextInt();
        nums = new int[B];
        int Target = sc.nextInt();

        for (int i = 0; i < B; i++) {
            nums[i] = sc.nextInt();
        }for(int j=0;j<nums.length;j++){
            for(int x =j+1;x<nums.length;x++){
                if(nums[j]+nums[x] == Target){
                    System.out.println(nums[j] + nums[x]);
                }
            }
        }
        }
}



