import java.util.HashMap;

class Solution {
    public int subarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int num : nums) {

            sum += num;

            // Check whether required prefix sum exists
            if (map.containsKey(sum - k)) {
                count += map.get(sum - k);
            }

            // Store current prefix sum
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}

/*

560. Subarray Sum Equals K 


Approach: Prefix Sum + HashMap

Problem: Count the number of contiguous, non-empty subarrays whose sum equals k.
Key Concept
- Prefix Sum = cumulative sum of elements.
- Use HashMap to store the frequency of previous prefix sums.
- Check whether currentSum - k exists in the HashMap.
[ previousSum = currentSum-k ]

Important Points
1. map.put(0, 1) handles subarrays starting from index 0.
2. sum - k finds the required previous prefix sum.
3. HashMap stores prefix sum frequencies.
4. Negative numbers are allowed.
5. Sliding Window is not generally suitable for this problem.

Complexity
- Time: O(n)
- Space: O(n)
*/
