class Solution {

    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxWater = 0;

        while (left < right) {

            int width = right - left;
            int h = Math.min(height[left], height[right]);
            int area = width * h;

            maxWater = Math.max(maxWater, area);

            // Move smaller height pointer
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxWater;
    }

    public static void main(String[] args) {
        int height[] = {1,8,6,2,5,4,8,3,7};
        Solution obj = new Solution();
        System.out.println(obj.maxArea(height));
    }
}



/*
Problem: Container With Most Water
LeetCode: 11
Difficulty: Medium

Pattern: Two Pointers

Concepts:
1. Left and Right pointers
2. Calculate width
3. Find minimum height
4. Calculate area
5. Update maximum area
6. Move smaller height pointer

Formula:
Area = (right - left) * min(height[left], height[right])

Time Complexity: O(n)
Space Complexity: O(1)

Key Learning:
Move the pointer having smaller height
to search for a potentially larger area.
*/
