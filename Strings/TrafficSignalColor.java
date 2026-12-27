/*Question : You are given an integer timer representing the remaining time (in seconds) on a traffic signal.

The signal follows these rules:
    * If timer == 0, the signal is "Green"
    * If timer == 30, the signal is "Orange"
    * If 30 < timer <= 90, the signal is "Red"
Return the current state of the signal. If none of the above conditions are met, return "Invalid".*/
// Time Complexity :  O(1)
// Space Complexity : O(1)
package Strings;

public class TrafficSignalColor {
    public static String trafficSignal(int timer) {
        String result;
        if (timer == 0) {
            result = "Green";
        } else if (timer == 30) {
            result = "Orange";
        } else if (timer > 30 && timer <= 90) {
            result = "Red";
        } else {
            result = "Invalid";
        }
        return result;
    }

    public static void main(String[] args) {
        int timer = 60;
        System.out.println(trafficSignal(timer)); // Output: "Red"

        timer = 30;
        System.out.println(trafficSignal(timer)); // Output: "Orange"

        timer = 5;
        System.out.println(trafficSignal(timer)); // Output: "Invalid"

        timer = 0;
        System.out.println(trafficSignal(timer)); // Output: "Green"
    }
}
