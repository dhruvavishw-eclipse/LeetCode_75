import java.util.*;
public class _19_LC_724_Find_Pivot_Index {
    public static void main(String RCB []){
         int[] nums = new int[]{1, 7, 3, 6, 5, 6};


         System.out.println(pivotIndex(nums));  // 3
    }
    
    public static int pivotIndex(int[] nums) {
        int n=nums.length;
        int sum=0;

        for(int ele: nums){
            sum += ele;
        }
         
        int left=0;
        int right=0;
        int cSum=0;
        
        for(int i=0;i<n;i++){
            left =cSum;
            right= sum - left -nums[i];

            if(right ==left) return i;

            cSum +=nums[i];
        }
        
     return -1;
   
    }

}


