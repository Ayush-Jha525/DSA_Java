/*Question : Given an integer array of size n, find all elements that appear more than ⌊n / 3⌋ times.*/
//Time Complexity - O(n)
//Space Complexity - O(n)
package Arrays;

import java.util.*;

public class MajorityElement_II {
    public static List<Integer> majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                map.put(nums[i], map.get(nums[i]) + 1);
            } else {
                map.put(nums[i], 1);
            }
        }
        int count = nums.length / 3;
        for (int i : nums) {
            if (map.containsKey(i)) {
                if (!(map.get(i) > count)) {
                    map.remove(i);
                }
            }
        }

        return new ArrayList<>(map.keySet());
    }

    public static void main(String[] args) {
        int[] nums = { 3, 3, 1, 4, 3, 2, 2, 2, 3, 2, 3 };
        System.out.println(majorityElement(nums));
    }
}
