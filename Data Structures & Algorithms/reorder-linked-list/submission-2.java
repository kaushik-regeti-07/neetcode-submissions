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
    public void reorderList(ListNode head) {
        if(head == null){
            return;
        }

        List<ListNode> values = new ArrayList<>();
        ListNode node = head;
        while(node != null){
            values.add(node);
            node = node.next;
        }

        int l=0;
        int r=values.size()-1;
        while(l<r){
            values.get(l).next = values.get(r);
            l++;
            if(l==r){
                break;
            }
            values.get(r).next = values.get(l);
            r--;
        }
        values.get(l).next = null;
    }
}
