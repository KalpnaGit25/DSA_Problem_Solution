
class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int low = 1;
        int high = 0;

        // Find maximum pile
        for (int pile : piles) {
            high = Math.max(high, pile);
        }

        while (low < high) {

            int mid = low + (high - low) / 2;
            int hours = 0;

            // Calculate total hours
            for (int pile : piles) {
                hours += (pile + mid - 1) / mid;
            }

            if (hours <= h) {
                high = mid;  // Try smaller speed
            } else {
                low = mid + 1; // Increase speed
            }
        }

        return low;
    }
}












### 875. Koko Eating Bananas

**Approach:** Binary Search on Answer

- Find the minimum and maximum possible eating speed.
- `low = 1`, `high = maximum pile`.
- Calculate total hours required at `mid` speed.
- If `hours <= h`, try a smaller speed (`high = mid`).
- Otherwise, increase speed (`low = mid + 1`).
- Return `low`.

**Formula:**
`ceil(pile / k) = (pile + k - 1) / k`

**Complexity:**
- Time: O(n log M)
- Space: O(1)

**Key Concept:** Binary Search on Answer + Ceiling Division.

