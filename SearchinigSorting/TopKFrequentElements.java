
class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Min Heap based on frequency
        PriorityQueue<Integer> pq =
            new PriorityQueue<>((a, b) ->
                map.get(a) - map.get(b));

        for (int num : map.keySet()) {
            pq.offer(num);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        // Store answer
        int[] ans = new int[k];

        for (int i = 0; i < k; i++) {
            ans[i] = pq.poll();
        }










        347. Top K Frequent Elements
Pattern: HashMap + Min Heap (PriorityQueue)

Approach:
1. Use HashMap to count the frequency of each element.
2. Create a Min Heap based on frequency.
3. Insert elements into the heap.
4. If heap size exceeds k, remove the smallest frequency element.
5. Return the remaining k elements.
Example:
Input: nums = [1,1,1,2,2,3], k = 2
Output: [1,2]


Java Concept:
- HashMap → Stores element and frequency.
- getOrDefault() → Counts occurrences.
- PriorityQueue → Maintains top K elements.
Complexity:
- Time: \(O(n + m\log k)\)
- Space: \(O(m+k)\)
Alternative Approach: Bucket Sort – \(O(n)\) time.

Key Point: Min Heap of size k removes the least frequent element and maintains the top k frequent elements.

        return ans;
    }
}
