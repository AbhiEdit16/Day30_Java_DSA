package Placement.DSA.Day7;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        String[] str = {"flower", "flow", "flight"};

        if (str == null || str.length == 0) {
            System.out.println("");
            return;
        }

        for (int j = 0; j < str[0].length(); j++) {
            char current = str[0].charAt(j);

            for (int i = 1; i < str.length; i++) {
                if (j >= str[i].length() || str[i].charAt(j) != current) {
                    System.out.println(str[0].substring(0, j));
                    return;
                }
            }
        }

        System.out.println(str[0]);
    }
}

// TC: O(n × m) SC: O(1)