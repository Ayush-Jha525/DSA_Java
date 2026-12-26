/*Question : You are given an array bulbs of integers between 1 and 100.
There are 100 light bulbs numbered from 1 to 100. All of them are switched off initially.

For each element bulbs[i] in the array bulbs:
If the bulbs[i]th light bulb is currently off, switch it on.
Otherwise, switch it off.
Return the list of integers denoting the light bulbs that are on in the end, sorted in ascending order. If no bulb is on, return an empty list.
*/
// Time Complexity :  O(n)
// Space Complexity : O(1)
package Arrays;

import java.util.*;

public class ToggleLightBulbs {
    public static List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] freq = new boolean[100];

        for (int i : bulbs) {
            freq[i - 1] = !freq[i - 1];
        }

        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            if (freq[i]) {
                list.add(i + 1);
            }
        }

        return list;
    }

    public static void main(String[] args) {
        List<Integer> bulbs = List.of(10, 30, 20, 10);
        System.out.println(toggleLightBulbs(bulbs)); // Output: [20,30]

        bulbs = List.of(100, 100);
        System.out.println(toggleLightBulbs(bulbs)); // Output: []
    }
}
