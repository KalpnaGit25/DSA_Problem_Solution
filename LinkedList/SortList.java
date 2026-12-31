class Solution {
    public ListNode sortList(ListNode head) {

        // Base case
        if (head == null || head.next == null) {
            return head;
        }

        // Find middle
        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;

        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        // Split list
        prev.next = null;

        // Sort both halves
        ListNode left = sortList(head);
        ListNode right = sortList(slow);

        // Merge sorted halves
        return merge(left, right);
    }

    private ListNode merge(ListNode l1, ListNode l2) {

        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        while (l1 != null && l2 != null) {

            if (l1.val <= l2.val) {
                curr.next = l1;
                l1 = l1.next;
            } else {
                curr.next = l2;
                l2 = l2.next;
            }

            curr = curr.next;
        }

        if (l1 != null) {
            curr.next = l1;
        }

        if (l2 != null) {
            curr.next = l2;
        }

        return dummy.next;
    }
}









### 148. Sort List

**Approach:** Merge Sort (Divide and Conquer)

**Key Steps:**
1. Find the middle using slow and fast pointers.
2. Split the linked list into two halves.
3. Recursively sort both halves.
4. Merge the sorted halves.

**Complexity:**
- Time: `O(n log n)`
- Space: `O(log n)` – recursion stack.

**Important:** Merge Sort is efficient for linked lists because it does not require random access to elements.

Remember: This problem combines three important concepts: Fast & Slow Pointers + Recursion + Merge Two Sorted Lists.

    
