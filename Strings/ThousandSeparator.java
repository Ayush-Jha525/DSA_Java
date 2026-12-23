/*Question : Given an integer n, add a dot (".") as the thousands separator and return it in string format.*/
//Time Complexity -  O(log n) 
//Space Complexity - O(log n)   
package Strings;

public class ThousandSeparator {
    public static String thousandSeparator(int n) {
        if (n == 0) {
            return "0";
        }
        StringBuilder result = new StringBuilder();
        int placeCount = 1;

        while (n != 0) {
            result.append(n % 10);
            n /= 10;

            if (n != 0 && placeCount % 3 == 0) {
                result.append('.');
            }
            placeCount++;
        }
        result.reverse();
        return result.toString();
    }

    public static void main(String[] args) {
        int n = 987;
        System.out.println(thousandSeparator(n));// Output: "987"

        n = 1234;
        System.out.println(thousandSeparator(n));// Output: "1.234"

        n = 12345678;
        System.out.println(thousandSeparator(n));// Output: "12.345.678"

        n = 0;
        System.out.println(thousandSeparator(n));// Output: "0"

        n = 567984;
        System.out.println(thousandSeparator(n));// Output: "567.984"
    }
}
