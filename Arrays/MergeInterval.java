//Merge Interval(Medium)
import java.util.*;

class Solution {
    public int[][] merge(int[][] intervals) {

        // Step 1: Sort intervals by starting point
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        // Step 2: Store merged intervals
        List<int[]> result = new ArrayList<>();

        // Step 3: Traverse intervals
        for (int[] current : intervals) {

            // If result is empty OR no overlap
            if (result.isEmpty() ||
                result.get(result.size() - 1)[1] < current[0]) {

                result.add(current);
            }
            else {
                // Merge overlapping intervals
                int[] last = result.get(result.size() - 1);

                last[1] = Math.max(last[1], current[1]);
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}






/*
 56. Merge Intervals

Pattern: Sorting + Greedy

Approach:
1. Sort intervals by starting point.
2. Create a result list.
3. Traverse each interval.
4. If the result is empty or there is no overlap, add the interval.
5. Otherwise, merge by updating the end value using `Math.max()`.

Important Conditions:

- No overlap: `last[1] < current[0]`
- Overlap: `current[0] <= last[1]`
- Merge: `last[1] = Math.max(last[1], current[1])`

Complexity:
- Time: O(n log n)
- Space: O(n)

Key Learning: Sorting makes overlapping intervals consecutive, allowing us to merge them in one traversal.

*/
