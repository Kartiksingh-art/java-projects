package Competative;

import java.util.Arrays;
import java.util.Scanner;

public class Newarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = { 5,2,4,6,1,3};
        int x = 3;
        Arrays.sort(arr);
        int low =0;
        int high = arr.length-1;
        boolean ans = false;
        while (low<=high) {
            int mid = low +(high-low)/2;
            if(arr[mid] == x){
                ans = true;
                break;
            }else if (arr[mid]<x){
                high = mid-1;
            }else if (arr[mid]>x){
                low = mid+1;
            }
        }
        if(ans){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }
    }
}
