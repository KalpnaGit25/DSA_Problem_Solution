
class Solution {
    public int findPeakElement(int[] nums) {
        int low = 0, high = nums.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] > nums[mid + 1]) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
}






162. Find Peak Element
- Pattern: Binary Search
- Approach:
  1. Initialize low = 0, high = n-1.
  2. Calculate mid = low + (high-low)/2.
  3. If nums[mid] > nums[mid+1], move high = mid.
  4. Otherwise, move low = mid+1.
  5. Return low when low == high.
Example:
Input:  [1,2,3,1]
Output: 2
Complexity:
- Time: \(O(\log n)\)
- Space: \(O(1)\)
Key Points:
- Peak element is strictly greater than its neighbors.
- Multiple peaks are possible.
- Compare mid with mid+1.
- Uses Binary Search to achieve \(O(\log n)\).





