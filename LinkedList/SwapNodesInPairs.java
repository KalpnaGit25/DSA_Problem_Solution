class Solution {
    public ListNode swapPairs(ListNode head) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;

        while (prev.next != null &&
               prev.next.next != null) {

            ListNode first = prev.next;
            ListNode second = first.next;

            // Swap nodes
            first.next = second.next;
            second.next = first;
            prev.next = second;

            // Move to next pair
            prev = first;
        }

        return dummy.next;
    }
}









### 24. Swap Nodes in Pairs (Medium)

Topic: Linked List | Pointer Manipulation

Approach: Iterative + Dummy Node

Problem: Swap every two adjacent nodes without modifying their values.

Example:
- Input: 1 → 2 → 3 → 4
- Output: 2 → 1 → 4 → 3

Logic:
1. Create a dummy node before the head.
2. Use `prev`, `first` and `second` pointers.
3. Swap nodes by changing their `next` connections.
4. Move `prev` to the first node of the swapped pair.
5. Repeat until fewer than two nodes remain.

Complexity:
- Time: O(n)
- Space: O(1)

Key Learning: Use a dummy node to simplify head changes and pointer manipulation. Swap node links instead of node values.
