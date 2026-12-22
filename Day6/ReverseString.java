package Placement.DSA.Day6;

public class ReverseString {
    public static void main(String[] args) {
        String str="Abhishek";
        StringBuilder sb=new StringBuilder();


        for (int i = str.length()-1; i >=0 ; i--) {
            sb.append(str.charAt(i));
        }
        System.out.println(sb);
    }
}
// TC: O(n) SC: O(n)