package linkedlist;

public class LLInsertAfter {
    public static void main(String[] args) {
        ListNode head = new ListNode(10);
        head.next = new ListNode(20);
        head.next.next = new ListNode(30);


        int val = 20;
        ListNode curr1 = head;
        ListNode x = new ListNode(10);
        while (curr1 != null) {
            if(curr1.val == val){
                x.next = curr1.next;
                curr1.next = x;
                break;
            }
            curr1 = curr1.next;
        }

        ListNode curr2 = head;
        while (curr2 != null) {
            System.out.println(curr2.val);
            curr2 = curr2.next;
        }
    }
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
}
