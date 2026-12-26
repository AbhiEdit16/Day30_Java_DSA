package Placement.DSA.Day9;

public class SearchInRotatedSortedArray {
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;
        int low=0;
        int high=arr.length-1;
        int found=-1;

        while (low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                found=mid;
                break;
            } else if (arr[low]<=arr[mid]) {
                if (target >= arr[low] && target < arr[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }else{
                if (target > arr[mid] && target <= arr[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        if (found==-1){
            System.out.println("Target not Found");
        }else {
            System.out.println("Target Found at index: "+found);
        }
    }
}
