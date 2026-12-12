
class Solution {
    public int search(int[] nums, int target) {

        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            // Target found
            if (nums[mid] == target) {
                return mid;
            }

            // Left half is sorted
            if (nums[low] <= nums[mid]) {

                if (target >= nums[low] &&
                    target < nums[mid]) {

                    high = mid - 1;

                } else {
                    low = mid + 1;
                }

            }

            // Right half is sorted
            else {

                if (target > nums[mid] &&
                    target <= nums[high]) {

                    low = mid + 1;

                } else {
                    high = mid - 1;
                }
            }
        }
        
        return -1;
    }
}


        /*
        # 33. Search in Rotated Sorted Array

 Medium  Levwl Problem.....
[ Modified Binary Search ]

### Approach
- Use two pointers: `low = 0` and `high = n - 1`.
- Calculate `mid` using binary search.
- If `nums[mid] == target`, return `mid`.
- Identify which half of the array is sorted.

### Key Logic

**1. Left Half Sorted**
- Condition: `nums[low] <= nums[mid]`
- Check if target lies between `nums[low]` and `nums[mid]`.
- If yes: `high = mid - 1`
- Otherwise: `low = mid + 1`

**2. Right Half Sorted**
- Otherwise, the right half is sorted.
- Check if target lies between `nums[mid]` and `nums[high]`.
- If yes: `low = mid + 1`
- Otherwise: `high = mid - 1`

### Important Observations
- A rotated sorted array always has at least one sorted half.
- Use the sorted half to decide where the target can exist.
- Eliminate half of the search space in every iteration.
- Since elements are distinct, identifying the sorted half is straightforward.

### Complexity Analysis
- **Time Complexity:** O(log n)
- **Space Complexity:** O(1)

### Edge Cases
- Target exists at the first index.
- Target exists at the last index.
- Target is not present.
- Array contains only one element.
- Array is not rotated.

### Key Takeaway
Modified Binary Search = Identify the sorted half + Check target range + Eliminate the unnecessary half.
        */
