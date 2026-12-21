package Placement.DSA.Day5;

import java.util.HashMap;

public class MajorityElement {
    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 1, 2, 2, 2};
       // int[] arr = {1, 1, 2, 2, 3, 3};
        int half=0;
        boolean noMajority=true;
        HashMap<Integer, Integer> hp=new HashMap<>();
        for (int i = 0; i <arr.length ; i++) {
            if(hp.containsKey(arr[i])){
                int count=hp.get(arr[i]);
                hp.put(arr[i], count+1);
            }else{
                hp.put(arr[i],1);
            }
        }
        if(arr.length>0){
            half=arr.length/2;
        }

        for (int i : hp.keySet()){
            if(hp.get(i)>half){
                System.out.println(i);
                noMajority=false;
            }


        }
        if(noMajority){
            System.out.println("No Majority Element Found");
        }
    }
}
// TC: O(n)
// SC: O(k)