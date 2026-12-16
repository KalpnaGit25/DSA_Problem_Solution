
import java.util.*;

class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {

        Set<String> set = new HashSet<>(wordDict);

        int n = s.length();

        boolean[] dp = new boolean[n + 1];

        dp[0] = true;

        for (int i = 1; i <= n; i++) {

            for (int j = 0; j < i; j++) {

                if (dp[j] && set.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[n];
    }
}




### 139. Word Break

- **Approach:** Dynamic Programming + HashSet.
- Store dictionary words in a HashSet for efficient lookup.
- Create a boolean DP array of size `n + 1`.
- Initialize `dp[0] = true` (empty string).
- Check every possible partition of the string.
- If `dp[j]` is true and `s.substring(j, i)` exists in the dictionary, mark `dp[i] = true`.
- Return `dp[n]`.

**Key Learning:**
- Prefix-based Dynamic Programming.
- String partitioning.
- HashSet lookup.
- Reusing dictionary words is allowed.

**Time Complexity:** O(n² × m) for this implementation.

**Space Complexity:** O(n + d), excluding substring-related temporary allocations.
