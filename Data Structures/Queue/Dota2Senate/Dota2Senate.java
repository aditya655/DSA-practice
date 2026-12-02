// LeetCode 649 - Dota2 Senate
// Category: Queue
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
In the world of Dota2 there are two parties: Radiant and Dire. The senate has senators from both parties and votes on a change in rounds.

In each round, every senator who still has their rights, going in order, can do exactly one of these:
- Ban one senator's rights: the banned senator loses all rights in this round and every later round.
- Announce victory: if every senator who still has rights is from the same party, that party wins.

You're given a string senate where senate[i] is 'R' (Radiant) or 'D' (Dire), giving the party of each senator in voting order. The round-based process starts with the first senator and goes to the last, then repeats. Senators who lost their rights are skipped.

Every senator plays the best strategy for their own party. Predict which party wins: return "Radiant" or "Dire".

Examples

Input:  senate = "RD"
Output: "Radiant"
# The R senator bans the D senator. In round 2, R is the only one left with rights and announces victory.

Input:  senate = "RDD"
Output: "Dire"
# R bans the first D. The second D bans R. In round 2, only D has rights.

Constraints

n == length of senate
1 ≤ n ≤ 10⁴
senate[i] is 'R' or 'D'.
*/

package Queue.Dota2Senate;

import java.util.*;

class Solution {
    public String predictPartyVictory(String senate) {
        return ""; // TODO
    }
}
