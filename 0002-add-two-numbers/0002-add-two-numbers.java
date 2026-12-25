/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */


//  1. Ek dummy node create karo.
// 2. Ek current pointer dummy par rakho.
// 3. carry = 0 initialize karo.
// 4. Jab tak l1 != null OR l2 != null OR carry != 0:
//    - First list ki value lo, agar null hai toh 0.
//    - Second list ki value lo, agar null hai toh 0.
//    - Dono values aur carry add karo.
//    - digit = sum % 10.
//    - carry = sum / 10.
//    - New node create karke answer list mein add karo.
//    - Available lists ke pointers aage badhao.
// 5. dummy.next return karo.

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ListNode dummy = new ListNode(-1);
        ListNode current = dummy;

        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {

            int x = (l1 != null) ? l1.val : 0;
            int y = (l2 != null) ? l2.val : 0;

            int sum = carry + x + y;

            int digit = sum % 10;
            carry = sum / 10;

            current.next = new ListNode(digit);
            current = current.next;

            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }

        return dummy.next;
    }
}
