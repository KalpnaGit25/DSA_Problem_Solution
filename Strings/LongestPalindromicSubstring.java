
class Solution {
    public String longestPalindrome(String s) {

        int start = 0, maxLen = 0;

        for (int i = 0; i < s.length(); i++) {

            // Odd length palindrome
            int len1 = expand(s, i, i);

            // Even length palindrome
            int len2 = expand(s, i, i + 1);

            int len = Math.max(len1, len2);

            if (len > maxLen) {
                maxLen = len;
                start = i - (len - 1) / 2;
            }
        }

        return s.substring(start, start + maxLen);
    }

    private int expand(String s, int left, int right) {

        while (left >= 0 &&
               right < s.length() &&
               s.charAt(left) == s.charAt(right)) {

            left--;
            right++;
        }

        return right - left - 1;
    }
}

## 5. Longest Palindromic Substring

**Approach:** Expand Around Center (Two Pointers)

- A palindrome reads the same forward and backward.
- Consider every index as a possible center.
- Check both odd-length and even-length palindromes.
- Expand left and right while characters match.
- Update the starting index and maximum length.

**Important:**
- Odd palindrome: `expand(s, i, i)`
- Even palindrome: `expand(s, i, i + 1)`
- Use `substring(start, start + maxLen)` to return the answer.

**Complexity:**
- Time: O(n²)
- Space: O(1)

**Key Concept:** Every palindrome has a center, so expanding around each possible center helps find the longest palindrome efficiently.





