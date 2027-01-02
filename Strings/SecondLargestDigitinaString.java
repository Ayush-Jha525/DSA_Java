/*Question : Given an alphanumeric string s, return the second largest numerical digit that appears in s, or -1 if it does not exist.
An alphanumeric string is a string consisting of lowercase English letters and digits.*/
// Time Complexity :  O(n)
// Space Complexity : O(1)
package Strings;

public class SecondLargestDigitinaString {
    public static int secondHighest(String s) {
        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);

            if (Character.isDigit(current)) {
                int num = current - '0';
                if (largest < num) {
                    secondLargest = largest;
                    largest = num;
                } else if (largest > num && secondLargest < num) {
                    secondLargest = num;
                }
            }
        }

        return secondLargest;
    }

    public static void main(String[] args) {
        String s = "dfa12321afd";
        System.out.println(secondHighest(s)); // Output : 2

        s = "abc1111";
        System.out.println(secondHighest(s)); // Output : -1

        s = "abc1";
        System.out.println(secondHighest(s)); // Output : -1

        s = "abc";
        System.out.println(secondHighest(s)); // Output : -1

        s = "abc2211";
        System.out.println(secondHighest(s)); // Output : 1
    }
}
