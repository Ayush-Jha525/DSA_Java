/*Question : Given an integer array nums, handle multiple queries of the following type:
Calculate the sum of the elements of nums between indices left and right inclusive where left <= right.
Implement the NumArray class:
    * NumArray(int[] nums) Initializes the object with the integer array nums.
    * int sumRange(int left, int right) Returns the sum of the elements of nums between indices left and right inclusive (i.e. nums[left] + nums[left + 1] + ... + nums[right]).*/
//Time Complexity - Constructor : O(n) , sumRange method : O(1)
//Space Complexity - O(n)
package Arrays;

class NumArray {
    int[] prefixSum;

    public NumArray(int[] nums) {
        prefixSum = new int[nums.length];

        int currentSum = nums[0];
        prefixSum[0] = currentSum;

        for (int i = 1; i < nums.length; i++) {
            currentSum += nums[i];
            prefixSum[i] = currentSum;
        }
    }

    public int sumRange(int left, int right) {
        if (left == 0) {
            return prefixSum[right];
        }
        return prefixSum[right] - prefixSum[left - 1];
    }
}

public class RangeSumQuery {
    public static void main(String[] args) {
        int[] nums = { -2, 0, 3, -5, 2, -1 };
        NumArray obj = new NumArray(nums);

        System.out.println(obj.sumRange(0, 2)); // Output : 1
        System.out.println(obj.sumRange(2, 5)); // Output : -1
        System.out.println(obj.sumRange(0, 5)); // Output : -3
    }
}
