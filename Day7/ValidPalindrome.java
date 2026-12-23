package Placement.DSA.Day7;

public class ValidPalindrome {
    public static void main(String[] args) {
        String str="madam";
        int left=0;
        int right=str.length()-1;
        boolean ispalindrome=true;

        while(right>left){
            if(str.charAt(left)==str.charAt(right)){
                left++;
                right--;
            }else{
                ispalindrome=false;
                break;
            }
        }
        if (ispalindrome){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not Palindrome");
        }
    }
}
// TC: O(n) SC: O(1)