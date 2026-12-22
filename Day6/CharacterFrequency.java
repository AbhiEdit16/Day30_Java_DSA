package Placement.DSA.Day6;

import java.util.HashMap;

public class CharacterFrequency {
    public static void main(String[] args) {
        String str = "programming";
        int[] freq=new int[26];

        for (int i = 0; i <str.length() ; i++) {
         char ch=Character.toLowerCase(str.charAt(i));
            freq[ch - 'a']++;
        }

        for (int i = 0; i <26 ; i++) {
            if(freq[i]>0){
                System.out.println((char)('a' + i)+ " : " +freq[i]);
            }

        }
    }
}
// TC: O(n) SC: O(1)
