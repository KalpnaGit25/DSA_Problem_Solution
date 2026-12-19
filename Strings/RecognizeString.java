import java.util.*;

class Solution {
    public String reorganizeString(String s) {

        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> b[1] - a[1]
        );

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                pq.offer(new int[]{i, freq[i]});
            }
        }

        StringBuilder result = new StringBuilder();

        int[] prev = null;

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            result.append((char)(curr[0] + 'a'));
            curr[1]--;

            if (prev != null && prev[1] > 0) {
                pq.offer(prev);
            }

            prev = curr;
        }

        if (result.length() != s.length()) {
            return "";
        }

        return result.toString();
    }
}


/*

LeetCode 767 – Reorganize String

Pattern: Greedy + Max Heap (PriorityQueue)

Approach / Logic:
- Count the frequency of each character.
- Store characters with their frequencies in a Max Heap.
- Always pick the character with the highest frequency.
- Add it to the result and temporarily hold it.
- Insert the previously used character back into the heap if its frequency is greater than 0.
- This prevents two adjacent characters from being the same.
- If rearrangement is impossible, return "".
Important Condition:
[maxFrequency \leq \frac{n+1}{2}]
If this condition is false, return "".

Complexity:
- Time: (O(n)) – fixed 26 lowercase English letters.
- Space: (O(1)) – fixed-size frequency array and heap.

Key Points:
- Greedy selects the most frequent character first.
- Max Heap maintains maximum frequency.
- Previous character is temporarily stored to avoid repetition.
- Used when rearranging elements under adjacency constraints.
Similar Pattern: Task Scheduler (LeetCode 621).
*/
