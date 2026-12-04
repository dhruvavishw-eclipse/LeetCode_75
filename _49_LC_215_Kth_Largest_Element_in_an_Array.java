import java.util.*;
public class _49_LC_215_Kth_Largest_Element_in_an_Array {
    public static void main(String RCB []){
       int[] nums = new int[]{3, 2, 1, 5, 6, 4};
       int k = 2;

       System.out.println(findKthLargest(nums, k));  // 5
    }
    

    public static int findKthLargest(int[] nums, int k){
    // This is using Min Heap 
     PriorityQueue<Integer> pq= new PriorityQueue<>();

            for(int ele: nums){
                pq.add(ele);

                if(pq.size()>k){
                    pq.poll();
                }
            }
            return pq.peek();
        }
    

    // public int findKthLargest2(int[] nums, int k){
    //   This is using Max Heap 
    //     PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
    //     for(int ele: nums){
    //         pq.add(ele);
    //     }
    //     while(k -1>0){
    //         pq.poll();
    //         k--;
           
    //     }
    //     return pq.peek();
    //   }


}
