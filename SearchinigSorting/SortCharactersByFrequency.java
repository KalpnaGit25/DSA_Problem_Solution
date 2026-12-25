
class Solution {
    public String frequencySort(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        // Count frequency
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Create buckets
        List<Character>[] bucket = new ArrayList[s.length() + 1];

        for (char ch : map.keySet()) {
            int freq = map.get(ch);

            if (bucket[freq] == null) {
                bucket[freq] = new ArrayList<>();
            }

            bucket[freq].add(ch);
        }

        StringBuilder ans = new StringBuilder();

        // Traverse buckets in decreasing frequency
        for (int i = bucket.length - 1; i >= 1; i--) {

            if (bucket[i] != null) {
                for (char ch : bucket[i]) {

                    for (int j = 0; j < i; j++) {
                        ans.append(ch);
                    }
                }
            }
        }

        return ans.toString();
    }
}








# 451. Sort Characters By Frequency (Medium)

**Approach:** HashMap + Bucket Sort

### Algorithm
1. Count the frequency of each character using HashMap.
2. Create buckets of size `n + 1`.
3. Store characters at the index representing their frequency.
4. Traverse buckets from highest to lowest frequency.
5. Append each character according to its frequency.

### Example
Input: `"tree"`

Frequency:
- e → 2
- t → 1
- r → 1

Output: `"eetr"` or `"eert"`

### Complexity
- Time: O(n + k)
- Space: O(n + k)

### Key Concepts
- HashMap
- Frequency Counting
- Bucket Sort
- StringBuilder

### Important
- Higher frequency characters appear first.
- Characters with equal frequency can appear in any order.
- Bucket index represents character frequency.
- Alternative approach: HashMap + Max Heap.
