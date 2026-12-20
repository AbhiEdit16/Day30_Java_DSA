package Placement.DSA.Day4;

public class RemoveDuplicatesFromSA {
    public static void main(String[] args) {
        int[] arr={1, 1, 2, 2, 3, 4, 4};
        int len=arr.length;
        int pos=0;
        for (int i = 1; i < len; i++) {
            if(arr[i]!=arr[pos]){
                pos++;
                arr[pos]=arr[i];
            }

        }
        for (int i = 0; i <=pos ; i++) {
            System.out.println(arr[i]);
        }
    }
}
// TC: O(n) SC: O(1)