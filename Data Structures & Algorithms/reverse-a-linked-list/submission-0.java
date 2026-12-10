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

class Solution {
    public ListNode reverseList(ListNode head) {
        List<Integer> values = new ArrayList<>();
        ListNode node = head;
        while(node!=null){
            values.add(node.val);
            node = node.next;
        }

        node = head;
        int i = values.size()-1;
        while(node!=null){
            node.val=values.get(i);
            i--;
            node=node.next;
        }
        return head;
    }
}
