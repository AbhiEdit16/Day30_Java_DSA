
package Placement.DSA.Day6;

public class Anagram {
    public static void main(String[] args) {

        String str1 = "listen";
        String str2 = "silent";

        boolean isAnagram = true;

        if(str1.length()!=str2.length()){
            isAnagram=false;
        }else{
            int[] freq=new int[26];

            for (int i = 0; i <str1.length() ; i++) {
                char ch=Character.toLowerCase(str1.charAt(i));
                freq[ch - 'a']++;

            }
            for (int i = 0; i < str2.length() ; i++) {
                char ch=Character.toLowerCase((str2.charAt(i)));
                freq[ch -'a']--;
                
            }
            for (int i = 0; i <26 ; i++) {
                if(freq[i]!=0){
                    isAnagram=false;
                    break;
                }
                
            }
        }

        if (isAnagram) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not Anagram");
        }
    }
}

// TC: O(n) SC: O(1)