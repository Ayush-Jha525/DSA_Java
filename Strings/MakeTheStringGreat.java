/*Question : Given a string s of lower and upper case English letters.

A good string is a string which doesn't have two adjacent characters s[i] and s[i + 1] where:

 * 0 <= i <= s.length - 2
 * s[i] is a lower-case letter and s[i + 1] is the same letter but in upper-case or vice-versa.
 * To make the string good, you can choose two adjacent characters that make the string bad and remove them. You can keep doing this until the string becomes good.

Return the string after making it good. The answer is guaranteed to be unique under the given constraints.
Notice that an empty string is also good.*/
// Time Complexity :  O(n)
// Space Complexity : O(n)
package Strings;

public class MakeTheStringGreat {
    public static String makeGood(String s) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);

            int prev = result.length() - 1;

            if (!result.isEmpty() && Math.abs(result.charAt(prev) - current) == 32) {
                result.deleteCharAt(prev);
            } else {
                result.append(current);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String s = "aeEeRrroplane";
        System.out.println(makeGood(s)); // Output: "aeroplane"

        s = "abBAcC";
        System.out.println(makeGood(s)); // Output: ""

        s = "s";
        System.out.println(makeGood(s)); // Output: "s"

    }
}
