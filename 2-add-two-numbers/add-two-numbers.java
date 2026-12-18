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
// class Solution {
//     public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
//         ListNode ans = new ListNode(0);  // Dummy node
//         ListNode curr = ans;
//         int carry = 0;

//         while (l1 != null || l2 != null) {
//             int x = (l1 != null) ? l1.val : 0;
//             int y = (l2 != null) ? l2.val : 0;
//             int sum = carry + x + y;
//             carry = sum / 10;
//             curr.next = new ListNode(sum % 10);
//             curr = curr.next;

//             if (l1 != null) l1 = l1.next;
//             if (l2 != null) l2 = l2.next;
//         }

//         if (carry > 0) {
//             curr.next = new ListNode(carry);
//         }

//         return ans.next;  // Skip dummy node
//     }
// }
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        return solve(l1, l2, 0);
    }

    private ListNode solve(ListNode l1, ListNode l2, int carry) {
        // Base case: if both lists are empty AND no carry, stop recursion
        if (l1 == null && l2 == null && carry == 0) {
            return null;
        }

        // Extract values from nodes, or 0 if node is null
        int x = (l1 != null) ? l1.val : 0;
        int y = (l2 != null) ? l2.val : 0;

        int sum = x + y + carry;

        // Create new node 
        ListNode node = new ListNode(sum % 10);

        // Recursively compute next nodes
        node.next = solve(
            (l1 != null) ? l1.next : null,
            (l2 != null) ? l2.next : null,
            sum / 10
        );

        return node;
    }
}