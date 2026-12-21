package Placement.DSA.Day5;


//brute-force
//import java.util.Arrays;

//public class TwoSum {

//    public static int[] twoSum(int[] nums, int target){
//
//        for (int i = 0; i < nums.length; i++) {
//            for (int j = i+1; j < nums.length; j++) {
//                if (nums[i] + nums[j]==target) {
//
//                   return new int[]{i,j};
//
//                }
//            }
//
//        }
//
//        return new int[]{};
//    }
//
//    public static void main(String[] args) {
//        int[] nums={3,2,4};
//        int target=6;
//        int[] res=twoSum(nums, target);
//        System.out.println(Arrays.toString(res));
//
//
//    }
//}


//optimized HashMap implementations

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum{
    public static int[] twoSum(int[] nums, int target){
        HashMap<Integer, Integer> hp=new HashMap<>();

        for (int i = 0; i <nums.length ; i++) {
            int complement=target-nums[i];
            if (hp.containsKey(complement)) {
                return new int[] {hp.get(complement),i};
            }else{
                hp.put(nums[i],i);
            }
        }
        return new int[]{};
    }

public static void main(String[] args) {
        int[] nums={2,11,7,15};
        int target=9;
        int[] res=twoSum(nums, target);
        System.out.println(Arrays.toString(res));
}
}
// TC: O(n)
// SC: O(n)