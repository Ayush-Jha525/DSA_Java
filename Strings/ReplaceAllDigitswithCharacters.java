/*Question : You are given a 0-indexed string s that has lowercase English letters in its even indices and digits in its odd indices.
You must perform an operation shift(c, x), where c is a character and x is a digit, that returns the xth character after c.

For example, shift('a', 5) = 'f' and shift('x', 0) = 'x'.
For every odd index i, you want to replace the digit s[i] with the result of the shift(s[i-1], s[i]) operation.

Return s after replacing all digits. It is guaranteed that shift(s[i-1], s[i]) will never exceed 'z'.
Note that shift(c, x) is not a preloaded function, but an operation to be implemented as part of the solution.*/
//Time Complexity -  O(n) 
//Space Complexity - O(n) 
package Strings;

public class ReplaceAllDigitswithCharacters {
    public static String replaceDigits(String s) {
        char[] result = s.toCharArray();

        for (int i = 1; i < s.length(); i += 2) {
            result[i] = (char) (result[i - 1] + (result[i] - '0'));
        }
        return String.valueOf(result);
    }

    public static void main(String[] args) {
        String s = "a1c1e1";
        System.out.println(replaceDigits(s)); // Output: "abcdef"

        s = "a1b2c3d4e";
        System.out.println(replaceDigits(s)); // Output: "abbdcfdhe"
    }
}
