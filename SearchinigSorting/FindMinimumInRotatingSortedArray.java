
class Solution {
    public int findMin(int[] nums) {

        int low = 0;
        int high = nums.length - 1;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (nums[mid] > nums[high]) {
                low = mid + 1;
            } 
            else {
                high = mid;
            }
        }

        return nums[low];
    }
}





Find Minimum in Rotated Sorted Array
- Pattern: Binary Search
- Key idea: Compare middle element with the last element.
- If nums[mid] > nums[high] → Search right half.
- Otherwise → Search left half, including mid.
- Stop when low == high.
- Return nums[low].
Time: O(log n)

Space: O(1)

Important: Use high = mid, not mid - 1, because mid itself can be the minimum.
Remember: This solution works for a rotated sorted array with distinct elements.
