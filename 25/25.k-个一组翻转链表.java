/*
 * @lc app=leetcode.cn id=25 lang=java
 *
 * [25] K 个一组翻转链表
 */
class ListNode {
    public int val;
    public ListNode next;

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
   public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;
        ListNode curr = dummy;
        ListNode next = dummy;

        while (prev.next != null) {
            next = prev;
            for (int i = 0; i < k; i++) {
                if (next.next == null) {
                    return dummy.next;
                }
                next = next.next;

            }
            curr = next;
            prev=reverse(prev,curr);

        }
        return dummy.next;

    }
ListNode reverse(ListNode prev, ListNode tail) {
    ListNode first = prev.next;
    ListNode end = tail.next;      // 🔑 提前保存，永不修改
    ListNode curr = first;
    ListNode pre = end;            // pre 初始指向下一组

    while (curr != end) {          // 🔑 用 end 判断，不用 tail.next
        ListNode nxt = curr.next;
        curr.next = pre;
        pre = curr;
        curr = nxt;
    }

    prev.next = tail;
    return first;
}
}
// @lc code=end

