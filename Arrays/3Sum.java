/*
Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]] such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0.

Notice that the solution set must not contain duplicate triplets.
*/


import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        for(int i = 0; i < nums.length - 2; i++) {

            if(i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = nums.length - 1;

            while(left < right) {

                int sum = nums[i] + nums[left] + nums[right];

                if(sum == 0) {

                    result.add(Arrays.asList(
                            nums[i],
                            nums[left],
                            nums[right]
                    ));

                    while(left < right &&
                          nums[left] == nums[left + 1]) {
                        left++;
                    }

                    while(left < right &&
                          nums[right] == nums[right - 1]) {
                        right--;
                    }

                    left++;
                    right--;

                } else if(sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return result;
    }
}

//The main Logic of 3Sum Problem.......[ Sort → Fix One → Two Pointers → Check Sum → Skip Duplicates → Return ]

/*
Problem: 3Sum (LeetCode 15)

Approach: Sorting + Two Pointers

Important Concepts:
1. Sorting
2. Fixed Pointer
3. Two Pointers
4. Duplicate Handling
5. List of Lists

Time Complexity: O(n²)
Auxiliary Space: O(log n) for sorting stack

Pattern: Two Pointers
*/




