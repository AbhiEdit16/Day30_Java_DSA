package Placement.DSA.Day3;

public class ReverseArray {
    public static void main(String[] args) {
        int[] arr={10,20,40,30,50};
        int len=arr.length-1;
        int[] revarr=new int[len+1];

        for(int i=len;i>=0;i--){
            revarr[len-i]=arr[i];
        }
        for(int j=0; j<=len;j++){
            System.out.println(revarr[j]);
        }
    }
}
// TC: O(n) SC: O(n)