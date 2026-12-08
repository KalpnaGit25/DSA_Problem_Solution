/*
215. Kth Largest Element in an Array
Medium
Given an integer array nums and an integer k, return the kth largest element in the array.

Note that it is the kth largest element in the sorted order, not the kth distinct element.
*/

import java.util.*;

class Solution {
    public int findKthLargest(int[] nums, int k) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int num : nums) {

            pq.add(num);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        return pq.peek();
    }
}

/*
Important concepts to learn
- PriorityQueue: Java implementation of a heap.
- Min Heap: Smallest element stays at the root.
- pq.add(num) – inserts an element.
- pq.poll() – removes the smallest element.
- pq.peek() – returns the smallest element without removing it.
*/

/*
Using Priority Queue (Min Heap)
Concept: Maintain a Min Heap containing only the K largest elements.

Algorithm / Important Points:
1. Create a PriorityQueue to implement a Min Heap.
2. Traverse the complete array using a for-each loop.
3. Insert each element into the Priority Queue using pq.add(num).
4. Check whether the heap size is greater than K.
5. If size exceeds K, remove the smallest element using pq.poll().
6. Continue until all array elements are processed.
7. The heap now contains the K largest elements.
8. Return pq.peek() because the smallest element among these K elements is the Kth largest.
Time Complexity: O(n log k)

Space Complexity: O(k)
*/

//or

//by using array......tc O(n)
class Solution {
    public int findKthLargest(int[] nums, int k) {

        int largest = 0;

        for (int i = 0; i < k; i++) {

            largest = 0;

            for (int j = 1; j < nums.length; j++) {

                if (nums[j] > nums[largest]) {
                    largest = j;
                }
            }

            if (i == k - 1) {
                return nums[largest];
            }

            nums[largest] = Integer.MIN_VALUE;
        }

        return -1;
    }
}


