package Placement.DSA.Day2;

public class FactorsOfNumber {
    public static void main(String[] args) {
        int num=36;

        if(num>0){
            for(int i=1;i<=num; i++){
                if(num%i==0){
                    System.out.println(i);

                }
            }
        }

    }
}
//Complexity: O(n) time, O(1) space