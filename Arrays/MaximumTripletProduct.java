/*Question : Given an array arr, find the maximum product that can be obtained by multiplying any three elements of the array. Return the maximum triplet product.*/
//Time Complexity -  O(n) 
//Space Complexity - O(1) 
package Arrays;

public class MaximumTripletProduct {
    public static int maxTripletProduct(int[] arr) {
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE, max3 = Integer.MIN_VALUE;
        int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;

        for (int i : arr) {
            // Min values
            if (i < min1) {
                min2 = min1;
                min1 = i;
            } else if (i < min2) {
                min2 = i;
            }
            // Max Values
            if (i > max1) {
                max3 = max2;
                max2 = max1;
                max1 = i;
            } else if (i > max2) {
                max3 = max2;
                max2 = i;
            } else if (i > max3) {
                max3 = i;
            }

        }
        return Math.max((max1 * max2 * max3), (min1 * min2 * max1));
    }

    public static void main(String[] args) {
        int[] arr = new int[] { 1, 2, 3, 5 };
        System.out.println(maxTripletProduct(arr)); // Output: 30

        arr = new int[] { -3, -5, 1, 0, 8, 3, -2 };
        System.out.println(maxTripletProduct(arr)); // Output: 120

    }
}
