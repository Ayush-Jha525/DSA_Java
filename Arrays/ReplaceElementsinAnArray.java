/*Question : You are given a 0-indexed array nums that consists of n distinct positive integers. Apply m operations to this array, where in the ith operation you replace the number operations[i][0] with operations[i][1].

It is guaranteed that in the ith operation:
    * operations[i][0] exists in nums.
    * operations[i][1] does not exist in nums.
    * Return the array obtained after applying all the operations. */
//Time Complexity -  O(n + m)
//Space Complexity - O(n)
package Arrays;

import java.util.HashMap;

public class ReplaceElementsinAnArray {
    public static int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int i = 0; i < operations.length; i++) {
            int idx = map.get(operations[i][0]);
            nums[idx] = operations[i][1];

            map.remove(operations[i][0]);
            map.put(operations[i][1], idx);
        }
        return nums;
    }

    public static void printArr(int[] arr) {
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] nums = new int[] { 1, 2, 4, 6 };
        int[][] operations = new int[][] { { 1, 3 }, { 4, 7 }, { 6, 1 } };

        int[] result = arrayChange(nums, operations);
        printArr(result); // Output: [3,2,7,1]

        nums = new int[] { 1, 2 };
        operations = new int[][] { { 1, 3 }, { 2, 1 }, { 3, 2 } };

        result = arrayChange(nums, operations);
        printArr(result); // Output: [2,1]
    }
}
