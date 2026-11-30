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
*      AN   CN PV
* null < 1 < 2  3
*
*
*
*/


class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode currentNode = head;
        ListNode aheadNode = null;

        while(currentNode != null){
            ListNode prev = currentNode.next;
            currentNode.next = aheadNode;
            aheadNode = currentNode;
            currentNode = prev;
        }

        return aheadNode;
    }
}
