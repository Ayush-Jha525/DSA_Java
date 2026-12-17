/*Question : Given an array arr, find the maximum product that can be obtained by multiplying any three elements of the array. Return the maximum triplet product.*/
//Time Complexity -  O(n) 
//Space Complexity - O(n) 
package Arrays;

import java.util.HashMap;

public class DegreeofanArray {
    public static int findShortestSubArray(int[] nums) {
        HashMap<Integer, int[]> map = new HashMap<>();
        int degree = 0;

        for (int i = 0; i < nums.length; i++) {
            int current = nums[i];
            if (!map.containsKey(current)) {
                map.put(current, new int[] { 0, i, i });
            }
            map.get(current)[0]++;
            map.get(current)[2] = i;

            degree = Math.max(degree, map.get(current)[0]);
        }

        int length = Integer.MAX_VALUE;
        for (int[] value : map.values()) {
            if (value[0] == degree) {
                int strt = value[1];
                int end = value[2];

                length = Math.min(length, end - strt + 1);
            }
        }
        return length;
    }

    public static void main(String[] args) {
        int[] nums = new int[] { 1, 2, 2, 3, 1 };
        System.out.println(findShortestSubArray(nums)); // Output: 2

        nums = new int[] { 1, 2, 2, 3, 1, 4, 2 };
        System.out.println(findShortestSubArray(nums)); // Output: 6

        nums = new int[] { 1, 2, 2, 3, 1, 5, 5, 8, 9, 5 };
        System.out.println(findShortestSubArray(nums)); // Output: 5

    }
}
