/*Question : Given a string s and an array of strings words, determine whether s is a prefix string of words.
A string s is a prefix string of words if s can be made by concatenating the first k strings in words for some positive k no larger than words.length.
Return true if s is a prefix string of words, or false otherwise.*/
//Time Complexity -  O(n) 
//Space Complexity - O(1) 
package Strings;

public class CheckIfStringIsaPrefixofArray {
    public static boolean isPrefixString(String s, String[] words) {
        int idx = 0;

        for (int i = 0; i < words.length && idx < s.length(); i++) {
            String current = words[i];
            int n = current.length();

            if (idx + n > s.length()) {
                return false;
            }

            if (s.substring(idx, idx + n).equals(current)) {
                idx += n;
            } else {
                return false;
            }
        }
        return idx == s.length();
    }

    public static void main(String[] args) {
        String s = "abigaeroplane";
        String[] words = new String[] { "a", "big", "aeroplane", "apples" };
        System.out.println(isPrefixString(s, words)); // Output: true

        s = "abigaeroplane";
        words = new String[] { "apples", "a", "big", "aeroplane" };
        System.out.println(isPrefixString(s, words)); // Output: false
    }
}
