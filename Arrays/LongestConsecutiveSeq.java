//Longest Consecutive Sequence......


import java.util.HashSet;

class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        // Store all elements
        for (int num : nums) {
            set.add(num);
        }

        int longest = 0;

        for (int num : set) {

            // Check if num is the starting point
            if (!set.contains(num - 1)) {

                int current = num;
                int count = 1;

                // Count consecutive numbers
                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }
}


/*
Approach: HashSet (Optimal)

Key Points
- Use HashSet to store unique elements.
- HashSet provides O(1) average lookup.
- Find the starting point of a sequence using !set.contains(num - 1).
- Skip elements that have a previous consecutive number.
- Use a while loop to count consecutive elements.
- Update the maximum length using Math.max().
- Handles duplicate elements automatically.
- No sorting required.


Complexity Analysis
- Time Complexity: O(n) – Average case.
- Space Complexity: O(n).

Important Concepts
- HashSet
- Hashing
- Consecutive Sequence
- Sequence Starting Point
- Optimal Array Traversal
Key Learning
Avoid unnecessary traversal by starting sequence counting only from the first element of each consecutive sequence.
*/

/*
Algorithm (Step-by-step)
1. Insert all array elements into a HashSet.
2. Traverse the HashSet.
3. Check if num - 1 exists:
   - If yes → skip (not a starting point).
   - If no → it is the starting number.
4. Use a while loop to check num + 1, num + 2, etc.
5. Update longest using Math.max().
*/
