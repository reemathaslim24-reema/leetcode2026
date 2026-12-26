class Solution {

    public ListNode rotateRight(ListNode head, int k) {

        if (head == null || head.next == null || k == 0) {
            return head;
        }

        // Find length
        int n = 1;
        ListNode temp = head;

        while (temp.next != null) {
            temp = temp.next;
            n++;
        }

        // Handle large k
        k = k % n;

        if (k == 0) {
            return head;
        }

        // Step 1: Reverse entire list
        head = reverse(head);

        // Step 2: Reverse first k nodes
        ListNode newHead = reverseFirstK(head, k);

        // Step 3: Reverse remaining nodes
        head.next = reverse(head.next);

        return newHead;
    }

    // Reverse entire linked list
    public ListNode reverse(ListNode head) {

        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {

            ListNode next = curr.next;

            curr.next = prev;

            prev = curr;
            curr = next;
        }

        return prev;
    }

    // Reverse first k nodes
    public ListNode reverseFirstK(ListNode head, int k) {

        ListNode prev = null;
        ListNode curr = head;

        while (k > 0) {

            ListNode next = curr.next;

            curr.next = prev;

            prev = curr;
            curr = next;

            k--;
        }

        head.next = curr;

        return prev;
    }
}