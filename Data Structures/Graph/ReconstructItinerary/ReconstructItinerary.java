// LeetCode 332 - Reconstruct Itinerary
// Category: Graph
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given a list of airline tickets where tickets[i] = [from, to] is a flight from airport from to airport to. Reconstruct the itinerary in order and return it.

All the tickets belong to a man who departs from "JFK", so the itinerary must start with "JFK". If there are several valid itineraries, return the one that comes first in lexical order when read as a single string. For example, ["JFK", "LGA"] comes before ["JFK", "LGB"].

You may assume all tickets form at least one valid itinerary, and you must use every ticket exactly once.

Examples

Input:  tickets = [["MUC", "LHR"], ["JFK", "MUC"], ["SFO", "SJC"], ["LHR", "SFO"]]
Output: ["JFK", "MUC", "LHR", "SFO", "SJC"]

Input:  tickets = [["JFK", "SFO"], ["JFK", "ATL"], ["SFO", "ATL"], ["ATL", "JFK"], ["ATL", "SFO"]]
Output: ["JFK", "ATL", "JFK", "SFO", "ATL", "SFO"]
# ["JFK", "SFO", "ATL", "JFK", "ATL", "SFO"] is also valid, but it's lexically larger.

Constraints

1 ≤ length of tickets ≤ 300
tickets[i].length == 2
from.length == 3 and to.length == 3
from and to are uppercase English letters.
from != to
*/

package Graph.ReconstructItinerary;

import java.util.*;

class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        return new ArrayList<>(); // TODO
    }
}
