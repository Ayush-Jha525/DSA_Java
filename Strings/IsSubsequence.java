/*Question : Given two strings s and t, return true if s is a subsequence of t, or false otherwise.
A subsequence of a string is a new string that is formed from the original string by deleting some (can be none) of the characters without disturbing the relative positions of the remaining characters. (i.e., "ace" is a subsequence of "abcde" while "aec" is not).*/
//Time Complexity -  O(n) 
//Space Complexity - O(1) 
package Strings;

public class IsSubsequence {
    public static boolean isSubsequence(String s, String t) {
        int idx = 0;
        for (int i = 0; i < t.length() && idx < s.length(); i++) {
            if (s.charAt(idx) == t.charAt(i)) {
                idx++;
            }
        }
        if (idx == s.length()) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        String s = "abc";
        String t = "ahbgdc";
        System.out.println(isSubsequence(s, t)); // Output: true

        s = "axc";
        t = "ahbgdc";
        System.out.println(isSubsequence(s, t)); // Output: false
    }
}
