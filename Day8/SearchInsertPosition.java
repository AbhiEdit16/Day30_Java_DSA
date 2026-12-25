package Placement.DSA.Day8;

public class SearchInsertPosition {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 6};
        int target = 2;

        int low = 0;
        int high = arr.length - 1;
        int found = -1;


        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                found = mid;
                break;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }

        }

        if (found != -1) {
            System.out.println("Founded :" + found);
        } else {
            System.out.println("Target Not Found So Insert at Index: " + low);
        }

    }
}

// TC: O(log n)
// SC: O(1)
