package Placement.DSA.Day6;

public class Palindrome {
    public static void main(String[] args) {
        String str="Aabbaa";
//       StringBuilder sb=new StringBuilder();
//
//        for (int i = str.length()-1; i >=0 ; i--) {
//            sb.append(str.charAt(i));
//
//        }
//
//        if(str.toLowerCase().contentEquals(sb.toString().toLowerCase())){
//            System.out.println("Palindrome");
//        }else{
//            System.out.println("Not Palindrome");
//        }



//        StringBuilder sb=new StringBuilder(str);
//        int start=0;
//        int end=str.length()-1;
//        while (end>start){
//            char temp=sb.charAt(start);
//            sb.setCharAt(start, sb.charAt(end));
//            sb.setCharAt(end, temp);
//         start++;
//         end--;
//        }
//        if(sb.toString().equalsIgnoreCase(str)){
//            System.out.println("Palindrome");
//        }else{
//            System.out.println("Not Palindrome");
//        }

        int left=0;
        int right=str.length()-1;
        boolean isPalindrome=true;

        while(right>left){
            char start=Character.toLowerCase(str.charAt(left));
            char end=Character.toLowerCase(str.charAt(right));
            if(start!=end){
                    isPalindrome=false;
                }
                left++;
                right--;
            }
        if(isPalindrome){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not Palindrome");
        }


    }
}
// TC: O(n) SP: O(1)