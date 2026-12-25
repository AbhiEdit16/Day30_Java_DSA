package Placement.DSA.Day8;

public class FirstLastOccurrence {

    public static int firstFind(int[] arr, int target){
        int low=0;
        int high=arr.length-1;
        int first=-1;

        while (low<=high){
            int mid=low+(high-low)/2;

            if(arr[mid]==target){
                first=mid;
                high=mid-1;
            } else if (arr[mid]<target) {
                low=mid+1;
            }else {
                high=mid-1;
            }
        }
        return first;
    }

    public static int lastFind(int[] arr, int target){
        int low=0;
        int high=arr.length-1;
        int last=-1;

        while (low<=high){
            int mid=low+(high-low)/2;

            if(arr[mid]==target){
                last=mid;
                low=mid+1;
            } else if (arr[mid]<target) {
                low=mid+1;
            }else {
                high=mid-1;
            }
        }
        return last;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 2, 3, 4, 5, 5, 9};
        int target = 2;

        int[] arr1 = {1, 2, 2, 2, 3, 4, 5, 5, 9};
        int target1 = 7;

        int[] arr2 = {5};
        int target2 = 5;

        System.out.println("First Occurrence: " +firstFind(arr, target));
        System.out.println("Last Occurrence: "+lastFind(arr, target));

        System.out.println("First Occurrence: " +firstFind(arr1, target1));
        System.out.println("Last Occurrence: "+lastFind(arr1, target1));

        System.out.println("First Occurrence: " +firstFind(arr2, target2));
        System.out.println("Last Occurrence: "+lastFind(arr2, target2));
    }


}

// TC: O(log n)
// SC: O(1)