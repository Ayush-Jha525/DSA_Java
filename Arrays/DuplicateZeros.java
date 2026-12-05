/*Question : Given a fixed-length integer array arr, duplicate each occurrence of zero, shifting the remaining elements to the right.
Note that elements beyond the length of the original array are not written. Do the above modifications to the input array in place and do not return anything.*/
//Time Complexity -  O(n)
//Space Complexity - O(1)
package Arrays;

public class DuplicateZeros {
    public static void duplicateZeros(int[] arr) {
        int totalZeros = 0;
        for (int i : arr) {
            if (i == 0) {
                totalZeros++;
            }
        }

        int totalIdx = arr.length - 1 + totalZeros;

        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] == 0) {
                if (totalIdx < arr.length) {
                    arr[totalIdx] = 0;
                }
                totalIdx--;
                if (totalIdx < arr.length) {
                    arr[totalIdx] = 0;
                }
                totalIdx--;
            } else {
                if (totalIdx < arr.length) {
                    arr[totalIdx] = arr[i];
                }
                totalIdx--;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = { 1, 0, 2, 3, 0, 4, 5, 0 };
        duplicateZeros(arr);

        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
