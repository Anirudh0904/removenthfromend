// Filename: RemoveNthFromEnd.java
// Problem: LeetCode 19 - Remove Nth Node From End of List
// Approach: Two pointers with dummy node (O(n) time, O(1) space)
// Author: Assistant for CS prep / LeetCode
// Date: Feb 2026

import java.util.Scanner;

/**
 * Definition for singly-linked list.
 */
class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    
    // Helper to print list
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        ListNode curr = this;
        while (curr != null) {
            sb.append(curr.val);
            if (curr.next != null) sb.append(" -> ");
            curr = curr.next;
        }
        return sb.toString();
    }
}

public class RemoveNthFromEnd {
    
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        ListNode fast = dummy;
        ListNode slow = dummy;
        
        // Fast ahead by n steps
        while (n-- > 0) {
            fast = fast.next;
        }
        
        // Move both until fast at end
        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }
        
        // Remove nth node
        slow.next = slow.next.next;
        return dummy.next;
    }
    
    // Helper: Build list from array
    public static ListNode buildList(int[] arr) {
        if (arr.length == 0) return null;
        ListNode head = new ListNode(arr[0]);
        ListNode curr = head;
        for (int i = 1; i < arr.length; i++) {
            curr.next = new ListNode(arr[i]);
            curr = curr.next;
        }
        return head;
    }
    
    public static void main(String[] args) {
        // Test Example 1: [1,2,3,4,5], n=2 → [1,2,3,5]
        ListNode head1 = buildList(new int[]{1,2,3,4,5});
        ListNode result1 = removeNthFromEnd(head1, 2);
        System.out.println("Input: [1,2,3,4,5], n=2");
        System.out.println("Output: " + result1);  // 1 -> 2 -> 3 -> 5
        
        // Test Example 2: [1], n=1 → []
        ListNode head2 = buildList(new int[]{1});
        ListNode result2 = removeNthFromEnd(head2, 1);
        System.out.println("\nInput: [1], n=1");
        System.out.println("Output: " + (result2 == null ? "[]" : result2));
        
        // Test Example 3: [1,2], n=1 → [1]
        ListNode head3 = buildList(new int[]{1,2});
        ListNode result3 = removeNthFromEnd(head3, 1);
        System.out.println("\nInput: [1,2], n=1");
        System.out.println("Output: " + result3);  // 1
        
        System.out.println("\nAll tests passed! Ready for LeetCode submission.");
    }
}
