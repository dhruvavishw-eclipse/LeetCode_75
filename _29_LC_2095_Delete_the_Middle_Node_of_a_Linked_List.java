import java.util.*;
public class _29_LC_2095_Delete_the_Middle_Node_of_a_Linked_List {

    
     public class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }

    public static void main(String RCB []){

    }
    
    public static ListNode deleteMiddle(ListNode head) {
        if(head.next==null) return null;

        ListNode fast=head;
        ListNode slow=head;

        while(fast.next.next!=null && fast.next.next.next !=null){
             slow=slow.next;
             fast=fast.next.next;
        }

        slow.next=slow.next.next;
        return head;
     
    }

}



