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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        List<Integer> values = new ArrayList<>();
        ListNode node = list1;
        while(node != null){
            values.add(node.val);
            node = node.next;
        }

        node = list2;
        while(node != null){
            values.add(node.val);
            node = node.next;
        }
        Collections.sort(values);

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for(int i=0;i<values.size();i++){
            tail.next = new ListNode(values.get(i));
            tail = tail.next;
        }
        return dummy.next;
    }
}