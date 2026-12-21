package Placement.DSA.Day2;

public class ArmstrongNumber {
    public static void main(String[] args) {
        int num=153;
        int count=0;
        int original=num; //Original number preservation
        int input=num;

        int output=0;
        while(num>0){ //Digit counting
            count++;
            num/=10;
        }
         int numOfDigits=count;
        while(numOfDigits>0){
            int result=input%10; //Digit extraction
            int power=1;

            for(int i=1;i<=count;i++){ //Power calculation
                power=power*result;
            }

            output=output+power; //Sum of all powers
            numOfDigits--;
            input/=10;
        }
        if(original==output){ //Final comparison
            System.out.println("Number is Armstrong");
        }else{
            System.out.println("Number is not Armstrong");
        }

    }
}

//Complexity: O(d²)time, O(1) space, where d = number of digits.
