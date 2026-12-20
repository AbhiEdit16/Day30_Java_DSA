package Placement.DSA.Day4;

public class MissingNumber {
    public static void main(String[] args) {
        int[] arr = {3, 0, 1};
        int len=arr.length;
        long excepted=(long)(len*(len+1))/2;
        long actual=0;

        for (int i = 0; i <len ; i++) {
            actual+=arr[i];
        }
        long output=excepted-actual;
        System.out.println(output);
    }
}
