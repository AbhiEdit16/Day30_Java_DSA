package Placement.DSA.Day1;

public class DigitSum {
    public static void main(String[] args) {
        int digits=-538; //original number
        int sum=0; // intial sum
        int input=Math.abs(digits); //handles negative input
        while(input!=0){  //run until input becomes zero
            sum+=input%10;  //extracts the last digit and adding to sum
            input/=10; //removes the last digit
        }
        System.out.println("Sum: "+sum);

    }
}

//Complexity: O(d) time, O(1) space, where d = number of digits.