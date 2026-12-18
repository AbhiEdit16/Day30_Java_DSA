package Placement.DSA.Day2;

public class PrimeNumbers {
    public static void main(String[] args) {
       int n=9;
       boolean isPrime=true;

       if(n<=1){
           isPrime=false;
       }else{
           for(int i=2; i<n-1; i++){
              if(n%i==0){
                  isPrime=false;
                  break;
              }
           }
       }
       if(isPrime){
           System.out.println("Prime Number");
       }else{
           System.out.println("Not a Prime Number");
       }
    }
}
//Complexity: O(n) time, O(1) space