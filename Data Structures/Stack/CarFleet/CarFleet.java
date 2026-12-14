// LeetCode 853 - Car Fleet
// Category: Stack
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
There are n cars driving to the same destination along a one-lane road that is target miles long. You're given two arrays: position[i] is the starting mile of car i, and speed[i] is its speed in miles per hour.

Cars can't pass each other. When a faster car catches a slower car ahead, it slows down and they drive bumper-to-bumper at the slower speed from then on.

A car fleet is one car, or a group of cars driving together at the same position and speed. If a car catches up to a fleet exactly at the destination, it still counts as part of that fleet.

Return the number of car fleets that arrive at the destination.

Examples

Input:  target = 12, position = [10, 8, 0, 5, 3], speed = [2, 4, 1, 1, 3]
Output: 3
# Cars at 10 and 8 meet at mile 12 and form a fleet.
# The car at 0 never catches anyone, so it's a fleet on its own.
# Cars at 5 and 3 meet at mile 6 and arrive together as a fleet.

Input:  target = 10, position = [3], speed = [3]
Output: 1

Input:  target = 100, position = [0, 2, 4], speed = [4, 2, 1]
Output: 1

Constraints

n == length of position == length of speed
1 ≤ n ≤ 10⁵
0 < target ≤ 10⁶
0 ≤ position[i] < target
All values in position are unique.
0 < speed[i] ≤ 10⁶
*/

package Stack.CarFleet;

import java.util.*;

class Solution {
   public int carFleet(int target, int[] position, int[] speed) {
    int n = position.length;
    int[][] cars = new int[n][2];
    for (int i = 0; i < n; i++) {
        cars[i][0] = position[i];
        cars[i][1] = speed[i];
    }
    Arrays.sort(cars, (a, b) -> b[0] - a[0]); // closest to target first

    Stack<Double> fleetTimes = new Stack<>();
    for (int[] car : cars) {
        double time = (double) (target - car[0]) / car[1];
        if (fleetTimes.isEmpty() || fleetTimes.peek() < time) {
            fleetTimes.push(time); // slower than the fleet ahead, so it starts a new fleet
        }
    }
    return fleetTimes.size();
}
}
