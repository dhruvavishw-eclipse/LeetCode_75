import java.util.*;
public class _27_LC_933_Number_of_RecentCalls {
    public static void main(String RCB []){

    }
    
    Queue<Integer> q;

    public _27_LC_933_Number_of_RecentCalls() {       
            q =new LinkedList();
        
    }
    
    public  int ping(int t) {
        q.add(t);
        while(!q.isEmpty() && t - 3000> q.peek()){
            q.poll();  // It removes and returns the front element.
        }
        return q.size();
    }

}


class Solution {
    public ListNode deleteMiddle(ListNode head) {
        if(head.next==null){
            return null;
        }
        ListNode slow=head;
        ListNode fast=head;
        while(fast.next.next !=null && fast.next.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            
        }
        slow.next=slow.next.next;
        return head;
        
    }
}
