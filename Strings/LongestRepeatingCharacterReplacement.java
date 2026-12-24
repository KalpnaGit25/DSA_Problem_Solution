class Solution {
    public int characterReplacement(String s, int k) {

        int[] freq = new int[26];

        int left = 0;
        int maxFreq = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);
            freq[ch - 'A']++;

            maxFreq = Math.max(maxFreq, freq[ch - 'A']);

            while ((right - left + 1) - maxFreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}








424. Longest Repeating Character Replacement
Approach: Sliding Window + Two Pointers

Logic:
- Use left and right to maintain a sliding window.
- Use a frequency array to count characters.
- maxFreq stores the maximum frequency of a character.
- Calculate replacements needed:
\[
\text{Replacements} = \text{Window Size} - \text{maxFreq}
\]

- If replacements > k, shrink the window by moving left.
- Update the maximum window length.
Key Condition:
\[
(right-left+1)-maxFreq \leq k
\]

Example:
s = "AABABBA", k = 1
Output = 4


Complexity:
- Time: \(O(n)\)
- Space: \(O(1)\) — Fixed frequency array of 26.
Important Points:
- Variable-size sliding window.
- At most k replacements allowed.
- maxFreq helps minimize replacements.
- Find the longest valid substring.
Pattern: Sliding Window (Variable Size).
