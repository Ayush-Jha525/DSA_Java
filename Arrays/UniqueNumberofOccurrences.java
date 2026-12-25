/*Question : Given an array of integers arr, return true if the number of occurrences of each value in the array is unique or false otherwise.*/
// Time Complexity :  O(n)
// Space Complexity : O(n)
package Arrays;

import java.util.*;

class UniqueNumberofOccurrences {
    public static boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int i : arr) {
            if (!freq.containsKey(i)) {
                freq.put(i, 0);
            }
            freq.put(i, freq.get(i) + 1);
        }
        HashSet<Integer> set = new HashSet<>();
        for (Integer value : freq.values()) {
            if (set.contains(value)) {
                return false;
            }
            set.add(value);
        }
        return true;
    }

    public static void main(String[] args) {
        int[] arr = new int[] { 1, 2, 2, 1, 1, 3 };
        System.out.println(uniqueOccurrences(arr));// Output: true

        arr = new int[] { 1, 2 };
        System.out.println(uniqueOccurrences(arr));// Output: false

        arr = new int[] { -3, 0, 1, -3, 1, 1, 1, -3, 10, 0 };
        System.out.println(uniqueOccurrences(arr));// Output: true
    }

}
