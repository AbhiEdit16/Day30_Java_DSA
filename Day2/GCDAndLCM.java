package Placement.DSA.Day2;

public class GCDAndLCM {
    public static void main(String[] args) {
        int a=12,b=18;
        int gcd=0;
        for(int i=1; i<=a && i<=b ; i++){
            if(a%i==0 && b%i==0){
                gcd=i;
            }
        }
        int lcm=(a*b)/gcd;
        System.out.println("GCD: " +gcd);
        System.out.println("LCM: " +lcm);
    }
}
//Complexity: O(min(a,b)) time, O(1)  space