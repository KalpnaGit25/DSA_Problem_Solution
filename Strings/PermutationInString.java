
class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        if (n > m) return false;

        int[] count1 = new int[26];
        int[] count2 = new int[26];

        // Frequency of s1 and first window
        for (int i = 0; i < n; i++) {
            count1[s1.charAt(i) - 'a']++;
            count2[s2.charAt(i) - 'a']++;
        }

        // Compare first window
        if (Arrays.equals(count1, count2))
            return true;

        // Sliding window
        for (int i = n; i < m; i++) {

            // Add new character
            count2[s2.charAt(i) - 'a']++;

            // Remove old character
            count2[s2.charAt(i - n) - 'a']--;

            if (Arrays.equals(count1, count2))
                return true;
        }

        return false;
    }
}




### LeetCode 567 – Permutation in String

**Approach:** Fixed Size Sliding Window + Frequency Array

**Logic:**
1. Store character frequencies of `s1` in an array.
2. Create a window of size `s1.length()` in `s2`.
3. Maintain the window's character frequencies.
4. Add the incoming character and remove the outgoing character.
5. Compare both frequency arrays.
6. If they match, return `true`; otherwise, return `false`.

**Time Complexity:** O(26 × n) = O(n)

**Space Complexity:** O(1)

**Important:** No need to generate permutations. Just compare character frequencies.

**Pattern:** Sliding Window + Hashing / Frequency Counting.



