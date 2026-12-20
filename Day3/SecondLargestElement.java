package Placement.DSA.Day3;

public class SecondLargestElement {
    public static void main(String[] args) {
        int[] arr={20,10,16,50,30,25};
        int max=arr[0];
        int smax=arr[0];

        for (int i = 0; i < arr.length; i++) {

            if(arr[i]>max){
                smax=max;
                max=arr[i];
            }else if (arr[i] > smax && arr[i] < max) {
                  smax=arr[i];
            }

        }
        System.out.println(smax);
    }
}
//Complexity: O(n) time, O(1) space