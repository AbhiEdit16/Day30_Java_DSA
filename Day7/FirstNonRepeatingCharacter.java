package Placement.DSA.Day7;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String str="aabbcdd";

        for (int i = 0; i <str.length() ; i++) {
            char ch=str.charAt(i);
            boolean unique=true;

            for (int j = 0; j <str.length() ; j++) {
                if(j!=i && ch==str.charAt(j)){
                   unique=false;
                   break;
                }
            }
            if(unique){
                System.out.println(ch);
                return;
            }


        }
    }
}
// TC: 	O(n²) SC: O(1)