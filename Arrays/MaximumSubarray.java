class Solution {
    public int maxSubArray(int[] nums) {
        int currSum = nums[0];
        int maxSum = nums[0];

        for(int i = 1; i < nums.length; i++) {
            currSum = Math.max(nums[i], currSum + nums[i]);
            maxSum = Math.max(maxSum, currSum);
        }

        return maxSum;
    }
}

/*
 53. Maximum Subarray (Kadane's Algorithm)

**Approach:** Kadane's Algorithm (Dynamic Programming)

Key Points:
- Find the contiguous subarray with the maximum sum.
- currSum → Maximum sum ending at the current index.
- maxSum → Overall maximum subarray sum.
- At each index, choose between starting a new subarray or extending the previous one.

**Formula:**

currSum = Math.max(nums[i], currSum + nums[i]);
maxSum = Math.max(maxSum, currSum);


**Complexity Analysis:**
- Time Complexity: O(n)
- Space Complexity: O(1)

**Important:** Works with positive, negative, and mixed array elements. Handles all-negative arrays.


*/
