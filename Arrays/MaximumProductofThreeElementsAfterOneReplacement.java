/*Question : Write a function to find the longest common prefix string amongst an array of strings.
If there is no common prefix, return an empty string "".*/
//Time Complexity -  O(n) 
//Space Complexity - O(1) 
package Arrays;

public class MaximumProductofThreeElementsAfterOneReplacement {
    public static long maxProduct(int[] nums) {
        long firstMax = 0;
        long secondMax = 0;

        for (int i : nums) {
            long val = Math.abs((long) i);
            if (val > firstMax) {
                secondMax = firstMax;
                firstMax = val;
            } else if (val > secondMax) {
                secondMax = val;
            }
        }

        return firstMax * secondMax * 100000L;
    }

    public static void main(String[] args) {
        int[] nums = new int[] { -5, 7, 0 };
        System.out.println(maxProduct(nums)); // Output: 3500000

        nums = new int[] { -4, -2, -1, -3 };
        System.out.println(maxProduct(nums)); // Output: 1200000

        nums = new int[] { 0, 10, 0 };
        System.out.println(maxProduct(nums)); // Output: 0
    }
}
