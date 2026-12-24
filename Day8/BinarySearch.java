package Placement.DSA.Day8;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8,10};
        int target = 8;
        int high=arr.length-1;
        int low=0;
        boolean isTarget=false;

        while(high>=low){
         int mid= low + (high-low) / 2;

         if (arr[mid]==target){
             System.out.println(mid);
             isTarget=true;
             break;
         } else if (arr[mid]<target) {
             low=mid+1;
         }else {
             high=mid-1;
         }
        }
        if (!isTarget){
            System.out.println("Target Not Found");
        }

    }
}

// TC: O(log n)
// SC: O(1)