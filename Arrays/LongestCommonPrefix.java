/*Question : Write a function to find the longest common prefix string amongst an array of strings.
If there is no common prefix, return an empty string "".*/
//Time Complexity -  O(s)   s : total characters
//Space Complexity - O(n)   n : length(strs[0])
package Arrays;

public class LongestCommonPrefix {
    public static String longestCommonPrefix(String[] strs) {
        StringBuilder result = new StringBuilder(strs[0]);

        for (int i = 1; i < strs.length; i++) {
            String current = strs[i];
            if (current.length() < result.length()) {
                result.delete(current.length(), result.length());
            }
            for (int j = 0; j < result.length(); j++) {
                if (current.charAt(j) != result.charAt(j)) {
                    result.delete(j, result.length());
                    break;
                }
            }
            if (result.length() == 0) {
                return "";
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String[] strs = new String[] { "flower", "flow", "flight" };
        System.out.println(longestCommonPrefix(strs)); // Output: "fl"

        strs = new String[] { "dog", "racecar", "car" };
        System.out.println(longestCommonPrefix(strs)); // Output: ""
    }
}
