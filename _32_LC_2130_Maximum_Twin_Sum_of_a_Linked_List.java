import java.util.*;
public class _32_LC_2130_Maximum_Twin_Sum_of_a_Linked_List {
    
     public class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }

    public static void main(String RCB []){
       // This problem can also be solve by using stack, in this first we put all value in stack, then we initiate 
       // new loop till stack.size /2 && new variable "curr" from head of LL, then remove stack.top and add into 
       // curr ,then compare with Math.max in every iteration.



    //    This can also be solve by using slow and fast pointer, first we use both variable, then when fast reches 
       // end of ll , slow in mid, then start new variable from head then calculate
    }
    
    public static int pairSum(ListNode head){
        ListNode curr=head;
        ArrayList<Integer> arr=new ArrayList<>();

        while(curr!=null){
            arr.add(curr.val);
            curr=curr.next;
        }

        int i=0, j=arr.size()-1;
        int max=0;

        while(i<j){
           int sum= arr.get(i) + arr.get(j);
           max=Math.max(sum,max);
           i++;
           j--;
        }
        return max;
    }

}




