package Placement.DSA.Day5;

import java.util.HashMap;

public class DuplicateElements {
    public static void main(String[] args) {
          int[] arr = {2,6,1,2,3,4,6,7,1};
//        int[] arr = {1,2,3,4};
        HashMap<Integer,Integer> hp=new HashMap<>();
        for (int i = 0; i <arr.length ; i++) {
           if(hp.containsKey(arr[i])){
            int appear=hp.get(arr[i]);
             hp.put(arr[i], appear+1);

           }else{
               hp.put(arr[i], 1);
           }

        }
        boolean noDuplicates=true;
   for (int i : hp.keySet()){
       if(hp.get(i)>1){
           System.out.println(i);
           noDuplicates=false;

       }

   }
        if(noDuplicates){
            System.out.println("No Duplicates Found");
        }

    }
}
// TC: O(n)
// SC: O(k)