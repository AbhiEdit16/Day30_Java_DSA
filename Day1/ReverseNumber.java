package Placement.DSA.Day1;

public class ReverseNumber {
    public static void main(String[] args) {
        int num=1234;
        int output=0;
       while(num>0){
           int result=num%10; //extract last digit
           output=output*10+result; //Multiplying by 10 and Adding the new digit
           num/=10; //removes the last digit.

       }

        System.out.println(output);

    }
}
//Complexity: O(d) time, O(1) space, where d = number of digits.
