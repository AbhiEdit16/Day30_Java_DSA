package Placement.DSA.Day1;

public class CountDigits {
    public static void main(String[] args) {
        int num=0;
        int count=0;
       if(num==0) {
           count = 1;
       }else{
           while(num>0 ){

               num/=10;
               count++;
           }
       }
        System.out.println(count);

    }
}

//Complexity: O(d) time, O(1) space, where d = number of digits.
