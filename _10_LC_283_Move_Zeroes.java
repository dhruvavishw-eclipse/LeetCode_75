import java.util.*;
public class _10_LC_283_Move_Zeroes {
    public static void main(String RCB []){
         int[] nums = new int[]{0, 1, 0, 3, 12};

          moveZeroes(nums);
          for(int ele:nums){
             System.out.print( ele +" ");  // 1 3 12 0 0 
          }
    }
    
    public static void moveZeroes(int[] nums) {
        int n=nums.length;
        int j=0;

        for(int i=0;i<n;i++){
            if(nums[i]!=0){
                nums[j++]=nums[i];
            }
        }

        while(j<n){
            nums[j++]=0;
        }
    }

}


