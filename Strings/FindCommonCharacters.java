/*Question : Given a string array words, return an array of all characters that show up in all strings within the words (including duplicates). You may return the answer in any order.*/
//Time Complexity -  O(n * m)   n : length(words) | m : max string length
//Space Complexity - O(1)   
package Strings;

import java.util.*;

public class FindCommonCharacters {
    public static List<String> commonChars(String[] words) {
        int[] freq = new int[26];
        Arrays.fill(freq, Integer.MAX_VALUE);

        for (String str : words) {
            int[] count = new int[26];

            for (int i = 0; i < str.length(); i++) {
                count[str.charAt(i) - 'a']++;
            }
            for (int i = 0; i < 26; i++) {
                freq[i] = Math.min(freq[i], count[i]);
            }
        }

        ArrayList<String> result = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            for (int j = 0; j < freq[i]; j++) {
                result.add(String.valueOf((char) ('a' + i)));
            }
        }
        return result;
    }

    public static void main(String[] args) {
        String[] words = new String[] { "bella", "label", "roller" };
        System.out.println(commonChars(words)); // Output: ["e","l","l"]

        words = new String[] { "cool", "lock", "cook" };
        System.out.println(commonChars(words)); // Output: ["c","o"]
    }
}
