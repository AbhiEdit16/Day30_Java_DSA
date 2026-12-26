package Placement.DSA.Day9;

public class PeakElement {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 4, 2};
        int low=0;
        int high=arr.length-1;


        while (low<high){
            int mid=low+(high-low)/2;
            if(arr[mid+1]>arr[mid]){
                low=mid+1;

            } else{
                high=mid;

            }

        }
        System.out.println("Peak element: " +arr[low]+ " at index "+low);
    }
}

// TC: O(log n)
// SC: O(1)