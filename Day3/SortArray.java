package Placement.DSA.Day3;

public class SortArray {
    public static void main(String[] args) {
        int[] arr = {40, 10, 50, 20, 30};


        for (int i = 0; i <= arr.length-1; i++) {

            for (int j = i+1; j <arr.length ; j++) {
                if(arr[i]>arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        for (int i = 0; i <= arr.length-1; i++) {
            System.out.println(arr[i]);
        }
    }
}
// TC: O(n²) SC:O(1)
//output :
// 10
//20
//30
//40
//50