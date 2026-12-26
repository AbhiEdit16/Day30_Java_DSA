package Placement.DSA.Day9;

import java.util.Arrays;

public class Sort0s1sAnd2s {
    public static void main(String[] args) {
        int[] arr = {2, 0, 1, 2, 1, 0};
        int[] result=new int[arr.length];
        int k=0;

        for (int i = 0; i <3 ; i++) {
            for (int j = 0; j <arr.length ; j++) {
                if(i==arr[j]){
                    result[k]=i;
                    k++;
                }

            }

        }
        System.out.println(Arrays.toString(result));
    }
}

//TC: 	O(3n) = O(n)
//SC: O(n)
