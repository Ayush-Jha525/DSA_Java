/*Question : Given an array of integers arr, a lucky integer is an integer that has a frequency in the array equal to its value.
Return the largest lucky integer in the array. If there is no lucky integer return -1.*/
// Time Complexity :  O(n)
// Space Complexity : O(n)
package Arrays;

import java.util.*;

public class FindLuckyIntegerinanArray {
    public static int findLucky(int[] arr) {
        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int i : arr) {
            if (!freq.containsKey(i)) {
                freq.put(i, 0);
            }
            freq.put(i, freq.get(i) + 1);
        }

        int luckyNum = -1;
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            if (entry.getKey().equals(entry.getValue())) {
                luckyNum = Math.max(luckyNum, entry.getKey());
            }
        }

        return luckyNum;
    }

    public static void main(String[] args) {
        int[] arr = new int[] { 2, 2, 3, 4 };
        System.out.println(findLucky(arr));// Output: 2

        arr = new int[] { 1, 2, 2, 3, 3, 3 };
        System.out.println(findLucky(arr));// Output: 3

        arr = new int[] { 2, 2, 2, 3, 3 };
        System.out.println(findLucky(arr));// Output: -1
    }
}
