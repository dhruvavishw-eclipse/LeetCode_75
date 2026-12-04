import java.util.*;
public class _31_LC_206_Reverse_Linked_List {
     
    public class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }

    public static void main(String RCB []){

    }

    public static ListNode reverseList(ListNode head) {
         if(head==null || head.next ==null) return head;
         ListNode prev=null;
         ListNode Next=null;
         ListNode curr=head;

         while(curr !=null){
             Next=curr.next;
             curr.next=prev;
             prev=curr;
             curr=Next;
         }
        return prev;

        
        //  RECURSIVE APPROACH
        // if(head ==null ||head.next==null) return head;
        // ListNode newHead=reverseList( head.next);
        // head.next.next=head;
        // head.next=null;
        // return newHead;

    }

}


