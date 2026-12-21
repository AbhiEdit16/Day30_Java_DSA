package Placement.DSA.Day5;

import java.util.HashMap;

public class FrequencyCount {
    public static void main(String[] args) {
        int[] nums = {1, 2, 2, 3, 1, 1};

        HashMap<Integer, Integer> hp=new HashMap<>();
        for (int i = 0; i <nums.length; i++) {
            if(hp.containsKey(nums[i])){
                int count=hp.get(nums[i]);
                hp.put(nums[i],count+1);
            }else{
                hp.put(nums[i], 1);
            }
        }
        System.out.println(hp);
    }
}
// TC: O(n)
// SC: O(k)