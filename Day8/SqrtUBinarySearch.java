package Placement.DSA.Day8;

public class SqrtUBinarySearch {

    public static int findSqrt(int x){
        int low=0;
        int high=x;
        int ans=-1;
        if(x==0){
            return 0;
        } else if (x==1) {
            return 1;
        }else {
            while(low<=high){
                int mid=low+(high-low)/2;
                long val=mid*mid;
                if(val==x){
                    ans=mid;
                } else if (val<x) {
                    ans=mid;
                    low=mid+1;
                }else {
                    high=mid-1;
                }
            }
        }
        return ans;

    }

    public static void main(String[] args) {
        int x=8;
        System.out.println("Square Root Of " +x+ " is " +findSqrt(x));

    }
}

// TC: O(log x)
// SC: O(1)