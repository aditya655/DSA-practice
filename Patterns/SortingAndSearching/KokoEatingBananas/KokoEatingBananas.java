// LeetCode 875 - Koko Eating Bananas
// Category: SortingAndSearching
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Koko loves to eat bananas. There are n piles of bananas, and pile i has piles[i] bananas. The guards have left and will come back in h hours.

Koko picks an eating speed of k bananas per hour. Each hour, she chooses one pile and eats k bananas from it. If the pile has fewer than k bananas, she eats all of them and won't eat any more during that hour.

Koko likes to eat slowly, but she wants to finish all the bananas before the guards return.

Return the minimum integer k that lets her eat all the bananas within h hours.

Examples

Input:  piles = [3, 6, 7, 11], h = 8
Output: 4

Input:  piles = [30, 11, 23, 4, 20], h = 5
Output: 30

Input:  piles = [30, 11, 23, 4, 20], h = 6
Output: 23

Constraints

1 ≤ length of piles ≤ 10⁴
length of piles ≤ h ≤ 10⁹
1 ≤ piles[i] ≤ 10⁹
*/

package SortingAndSearching.KokoEatingBananas;

import java.util.*;

class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;
        for (int num : piles) {
            max = Math.max(max, num);
        }
        int minSpeed = 1, maxSpeed = max;
        while (minSpeed <= maxSpeed) {
            int mid = minSpeed + (maxSpeed - minSpeed) / 2;
            long hours = 0;                       // reset for each candidate speed
            for (int pile : piles) {
                hours += (pile + mid - 1) / mid;  // ceil(pile / mid)
            }
            if (hours <= h) {
                maxSpeed = mid - 1;               // mid works, so try slower
            } else {
                minSpeed = mid + 1;               // too slow, so go faster
            }
        }
        return minSpeed;
    }
}
