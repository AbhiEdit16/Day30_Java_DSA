package Placement.DSA.Day1;

public class PalidromeNumber {
    public static void main(String[] args) {
        int num=121;
        int org=num;
        int rev=0;

        while(num>0){
            int result=num%10;
            rev=rev*10+result;
            num/=10;
        }

        if(org==rev){
            System.out.println("Number is Palidrome");
        }else{
            System.out.println("Number is Not Palidrome");
        }
    }
}
//Complexity: O(d) time, O(1) space, where n = number of digits.