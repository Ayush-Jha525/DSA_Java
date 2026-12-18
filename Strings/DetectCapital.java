/*Question : We define the usage of capitals in a word to be right when one of the following cases holds:
    *   All letters in this word are capitals, like "USA".
    *   All letters in this word are not capitals, like "aeroplane".
    *   Only the first letter in this word is capital, like "Google".
Given a string word, return true if the usage of capitals in it is right.*/
//Time Complexity -  O(n) 
//Space Complexity - O(1) 
package Strings;

public class DetectCapital {
    public static boolean detectCapitalUse(String word) {
        boolean allCapital = true;
        boolean allSmall = true;
        boolean firstCapital = true;

        for (int i = 0; i < word.length(); i++) {
            char letter = word.charAt(i);

            if (letter >= 'A' && letter <= 'Z') {
                allSmall = false;
                if (i != 0) {
                    firstCapital = false;
                }
            } else if (letter >= 'a' && letter <= 'z') {
                allCapital = false;
            }

            if (!allCapital && !allSmall && !firstCapital) {
                return false;
            }
        }

        return (allCapital || allSmall || firstCapital);
    }

    public static void main(String[] args) {
        String word = "USA";
        System.out.println(detectCapitalUse(word)); // Output: true

        word = "FlaG";
        System.out.println(detectCapitalUse(word)); // Output: false
    }
}
