package Placement.DSA.Day3;

public class MinArrayElement {
    public static void main(String[] args) {
        int[] arr = {8, 3, -5, 12, 1, -9};
        int min=arr[0];

        for(int i=0;i<arr.length; i++){
            if(min>arr[i]){
                min=arr[i];
            }
        }
        System.out.println(min);
    }
}

//Time: O(n)
//Space: O(1)