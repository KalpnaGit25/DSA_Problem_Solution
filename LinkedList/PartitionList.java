class Solution {
    public ListNode partition(ListNode head, int x) {

        ListNode before = new ListNode(0);
        ListNode after = new ListNode(0);

        ListNode small = before;
        ListNode large = after;

        while (head != null) {

            if (head.val < x) {
                small.next = head;
                small = small.next;
            }
            else {
                large.next = head;
                large = large.next;
            }

            head = head.next;
        }

        large.next = null;
        small.next = after.next;

        return before.next;
    }
}














### 86. Partition List (Medium)

**Approach:** Two Dummy Nodes

- Create two lists: `before` and `after`.
- Store nodes < x in the first list.
- Store nodes >= x in the second list.
- Preserve the original relative order.
- Connect both lists at the end.
- Set `large.next = null` to avoid unwanted links.

**Complexity:**
- Time: O(n)
- Space: O(1)

**Key Concept:** Stable Linked List Partitioning using Two Pointers.
