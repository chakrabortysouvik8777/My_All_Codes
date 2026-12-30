class Solution {
    public int pairSum(ListNode head) {
        if (head == null){
            return 0;
        } else if (head.next.next == null){
            return (head.val + head.next.val);
        }

        ListNode slow = head, fast = head.next.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        slow.next = reverseList(slow.next);

        int max = Integer.MIN_VALUE;
        ListNode x = head, y = slow.next;
        while( y != null){
            int sum = x.val + y.val;

            if (max < sum){
                max = sum;
            }

            x = x.next;
            y = y.next;
        }

        slow.next = reverseList(slow.next); // to restore the list as original (not necessary)

        return max;
    }

    private ListNode reverseList(ListNode head) {
        ListNode prev = null, curr = head, next = null;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;        
    }
}
