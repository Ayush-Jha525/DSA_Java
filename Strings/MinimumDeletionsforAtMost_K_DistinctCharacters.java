/*Question : You are given a string s consisting of lowercase English letters, and an integer k.
Your task is to delete some (possibly none) of the characters in the string so that the number of distinct characters in the resulting string is at most k. Return the minimum number of deletions required to achieve this.*/
//Time Complexity -  O(n) 
//Space Complexity - O(1)   
package Strings;

import java.util.Arrays;

public class MinimumDeletionsforAtMost_K_DistinctCharacters {
    public static int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        Arrays.sort(freq);

        int remove = 0;
        for (int i = 0; i < 26 - k; i++) {
            remove += freq[i];
        }
        return remove;
    }

    public static void main(String[] args) {
        String s = "abc";
        int k = 2;
        System.out.println(minDeletion(s, k)); // Output: 1

        s = "aabb";
        k = 2;
        System.out.println(minDeletion(s, k)); // Output: 0
    }
}
