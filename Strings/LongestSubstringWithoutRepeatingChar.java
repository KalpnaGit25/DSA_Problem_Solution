
import java.util.*;

class Solution {
    public int lengthOfLongestSubstring(String s) {

        HashSet<Character> set = new HashSet<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(s.charAt(right));

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}





### 3. Longest Substring Without Repeating Characters

**Approach:** Sliding Window + HashSet

**Logic:**
- Use two pointers: `left` and `right`.
- Store unique characters in a HashSet.
- Expand the window using `right`.
- If a duplicate occurs, remove characters from the left until the window becomes valid.
- Update the maximum substring length.

**Formula:**
`Window Length = right - left + 1`

**Example:**
- Input: `s = "abcabcbb"`
- Output: `3`
- Longest substring: `"abc"`

**Complexity Analysis:**
- Time Complexity: `O(n)`
- Space Complexity: `O(min(n, charset))`

**Key Concepts:**
- Sliding Window
- Two Pointers
- HashSet
- Duplicate Detection

**Key Learning:** Maintain a window containing only unique characters to find the longest substring efficiently.
