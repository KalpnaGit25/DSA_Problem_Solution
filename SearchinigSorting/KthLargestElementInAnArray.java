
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









Kth Largest Element in an Array (LeetCode 215)
Approach: Min Heap (PriorityQueue)

Concept:

Use a Min Heap to maintain the k largest elements.

The smallest element among these k elements will be the Kth largest.

Algorithm:

Create a Min Heap using PriorityQueue.

Insert each array element into the heap.

If heap size exceeds k, remove the smallest element using poll().

After processing all elements, pq.peek() gives the Kth largest element.

Java Code:

PriorityQueue<Integer> pq = new PriorityQueue<>();

Time & Space Complexity:

Time:
O(nlogk)

Space: 
O(k)

Important Methods:

pq.add(num) – Inserts an element.

pq.poll() – Removes the smallest element.

pq.peek() – Returns the smallest element without removing it.

Key Point for Revision:

A Min Heap of size k stores the K largest elements, and its root (peek()) is the Kth largest element.

Pattern: Heap / Priority Queue (Top K Elements).








