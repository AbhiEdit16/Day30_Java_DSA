package Placement.DSA.Day3;

public class ReverseArray {
    public static void main(String[] args) {
        int[] arr={10,20,40,30,50};
        int len=arr.length-1;
        int left = 0;
        int right = len;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
        for(int j=0; j<=len;j++){
            System.out.println(arr[j]);
        }
    }
}
// TC: O(n) SC: O(n)