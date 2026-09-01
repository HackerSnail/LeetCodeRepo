/*
 * @lc app=leetcode.cn id=61 lang=java
 *
 * [61] 旋转链表
 */
// Definition for singly-linked list.
class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}
// @lc code=start

class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        int length = 0;
        ListNode dummy = new ListNode();
        dummy.next = head;
        ListNode index = dummy, pre = head;
        if (head == null) {
            return null;
        }
        while (index.next != null) {
            length++;
            index = index.next;
        }
        int rotateCount = k % length;
        if (rotateCount == 0) {
            return head;
        }
        index.next = head;
        ListNode node = dummy;
        for (int i = 0; i < length - rotateCount; i++) {
            node = node.next;
            pre = pre.next;
        }
        
        dummy.next = pre;
        node.next = null;
        return dummy.next;
    }
}
// @lc code=end
