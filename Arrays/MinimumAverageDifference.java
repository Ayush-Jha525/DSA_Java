/*Question : You are given a 0-indexed integer array nums of length n.
The average difference of the index i is the absolute difference between the average of the first i + 1 elements of nums and the average of the last n - i - 1 elements. Both averages should be rounded down to the nearest integer.
Return the index with the minimum average difference. If there are multiple such indices, return the smallest one.
Note:
* The absolute difference of two numbers is the absolute value of their difference.
* The average of n elements is the sum of the n elements divided (integer division) by n.
* The average of 0 elements is considered to be 0.*/
//Time Complexity -  O(n)
//Space Complexity - O(1)
package Arrays;

public class MinimumAverageDifference {
    public static int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return 0;
        }
        long totalSum = 0;
        for (int i : nums) {
            totalSum += i;
        }

        long currentSum = 0;
        int minIdx = 0;
        long minDiff = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            currentSum += nums[i];
            totalSum -= nums[i];

            long firstAvg = currentSum / (i + 1);
            long lastAvg = (i != n - 1) ? totalSum / (n - i - 1) : 0;

            long difference = Math.abs(firstAvg - lastAvg);

            if (difference < minDiff) {
                minIdx = i;
                minDiff = difference;
            }
        }
        return minIdx;
    }

    public static void main(String[] args) {
        int[] nums = new int[] { 2, 5, 3, 9, 5, 3 };
        System.out.println(minimumAverageDifference(nums)); // Output: 3

        nums = new int[] { 0 };
        System.out.println(minimumAverageDifference(nums)); // Output: 0

        nums = new int[] { 4, 2, 0 };
        System.out.println(minimumAverageDifference(nums)); // Output: 2

        nums = new int[] { 1, 2, 0 };
        System.out.println(minimumAverageDifference(nums)); // Output: 0
    }
}
