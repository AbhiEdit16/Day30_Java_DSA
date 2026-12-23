package Placement.DSA.Day7;

import java.util.HashMap;

public class StringCompression {
    public static void main(String[] args) {
        String str = "aaabbccccdd";
        StringBuilder sb=new StringBuilder();
        int count=1;

        for (int i = 0; i <str.length()-1 ; i++) {
            char ch=str.charAt(i);
            char next=str.charAt(i+1);

            if(ch==next){
                count++;
            }else {
                sb.append(ch).append(count);
                count=1;
            }
        }
        sb.append(str.charAt(str.length() - 1)).append(count);
        System.out.println(sb.toString());
    }
}
// TC: O(n) SC: O(n)