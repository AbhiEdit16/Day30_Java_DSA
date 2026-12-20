package Placement.DSA.Day4;

public class MoveZeros {
    public static void main(String[] args) {
        int[] arr = {0, 2, 0, 1};
        int len=arr.length;
        int nextpos=0;

        for (int i = 0; i <= len-1; i++) {
            if(arr[i]!=0){
                int temp=arr[nextpos];
                arr[nextpos]=arr[i];
                arr[i]=temp;
                nextpos++;
            }
        }
        for (int i = 0; i <=len-1 ; i++) {
            System.out.println(arr[i]);
        }
    }
}
// TC: O(n) SC: O(1)
