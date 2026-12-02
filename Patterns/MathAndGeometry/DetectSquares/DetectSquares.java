// LeetCode 2013 - Detect Squares
// Category: MathAndGeometry
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given a stream of points on the X-Y plane. Design an algorithm that:
- Adds new points from the stream into a data structure. Duplicate points are allowed and count as separate points.
- Given a query point, counts the ways to choose three points from the data structure so that, together with the query point, they form an axis-aligned square with positive area.

An axis-aligned square has all four sides the same length, with sides parallel or perpendicular to the x-axis and y-axis.

Implement the DetectSquares class:
- DetectSquares(): initializes the object with an empty data structure.
- void add(int[] point): adds point = [x, y] to the data structure.
- int count(int[] point): counts the ways to form axis-aligned squares with point = [x, y] as described above.

Example

Input:  ["DetectSquares", "add", "add", "add", "count", "count", "add", "count"]
        [[], [[3, 10]], [[11, 2]], [[3, 2]], [[11, 10]], [[14, 8]], [[11, 2]], [[11, 10]]]
Output: [null, null, null, null, 1, 0, null, 2]

Explanation:
add([3, 10]), add([11, 2]), add([3, 2])
count([11, 10]) -> 1       # square with corners [3,10], [11,2], [3,2], [11,10]
count([14, 8])  -> 0       # no square can be formed
add([11, 2])               # duplicates are allowed
count([11, 10]) -> 2       # the same square, using either copy of [11, 2]

Constraints

point.length == 2
0 ≤ x, y ≤ 1000
At most 3000 calls to add and count in total.
*/

package MathAndGeometry.DetectSquares;

import java.util.*;

class DetectSquares {
    public DetectSquares() {
        // TODO
    }

    public void add(int[] point) {
        // TODO
    }

    public int count(int[] point) {
        return 0; // TODO
    }
}
