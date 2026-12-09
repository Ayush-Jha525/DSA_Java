/*Question : You are given two strings s and sub. You are also given a 2D character array mappings where mappings[i] = [oldi, newi] indicates that you may perform the following operation any number of times:

Replace a character oldi of sub with newi.
Each character in sub cannot be replaced more than once.

Return true if it is possible to make sub a substring of s by replacing zero or more characters according to mappings. Otherwise, return false.
A substring is a contiguous non-empty sequence of characters within a string.*/
/* N = length(s) , M = length(sub), K = length(mappings) */
//Time Complexity -  O(K +(N*M))
//Space Complexity - O(K)
package Strings;

import java.util.*;

public class MatchSubstringAfterReplacement {
    public static boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character, Set<Character>> map = new HashMap<>();
        for (int i = 0; i < mappings.length; i++) {
            char key = mappings[i][0];
            char value = mappings[i][1];

            if (!map.containsKey(key)) {
                map.put(key, new HashSet<>());
            }
            map.get(key).add(value);
        }

        int n = s.length();
        for (int i = 0; i <= n - sub.length(); i++) {
            boolean isMatch = true;
            for (int j = 0; j < sub.length(); j++) {
                char currentS = s.charAt(i + j);
                char currentSub = sub.charAt(j);

                if (currentS == currentSub) {
                    continue;
                } else if (map.containsKey(currentSub) && map.get(currentSub).contains(currentS)) {
                    continue;
                } else {
                    isMatch = false;
                    break;
                }
            }

            if (isMatch) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String s = "fool3e7bar";
        String sub = "leet";
        char[][] mappings = new char[][] { { 'e', '3' }, { 't', '7' }, { 't', '8' } };

        System.out.println(matchReplacement(s, sub, mappings)); // Output : true

        s = "fooleetbar";
        sub = "f00l";
        mappings = new char[][] { { 'o', '0' } };

        System.out.println(matchReplacement(s, sub, mappings)); // Output : false
    }
}
