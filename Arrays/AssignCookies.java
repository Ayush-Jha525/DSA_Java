/*Question : Given an integer array nums, handle multiple queries of the following type:
Calculate the sum of the elements of nums between indices left and right inclusive where left <= right.
Implement the NumArray class:
    * NumArray(int[] nums) Initializes the object with the integer array nums.
    * int sumRange(int left, int right) Returns the sum of the elements of nums between indices left and right inclusive (i.e. nums[left] + nums[left + 1] + ... + nums[right]).*/
//Time Complexity -  O(N log N + M log M)
//Space Complexity - O(1)

package Arrays;

import java.util.Arrays;

public class AssignCookies {
    public static int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int student = 0;
        int cookie = 0;

        while (student < g.length && cookie < s.length) {
            if (s[cookie] >= g[student]) {
                cookie++;
                student++;
            } else {
                cookie++;
            }
        }
        return student;
    }

    public static void main(String[] args) {
        int[] g = { 1, 2, 3 };
        int[] s = { 1, 1 };
        System.out.println(findContentChildren(g, s)); // Output: 1

        g = new int[] { 1, 2 };
        s = new int[] { 1, 3, 2 };
        System.out.println(findContentChildren(g, s)); // Output: 2
    }
}
