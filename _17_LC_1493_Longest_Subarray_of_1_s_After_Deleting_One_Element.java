import java.util.*;
public class _17_LC_1493_Longest_Subarray_of_1_s_After_Deleting_One_Element {
    public static void main(String RCB []){
       int[] nums = new int[]{0, 1, 1, 1, 0, 1, 1, 0, 1};

       System.out.println(longestSubarray(nums)); // 5
    }
    
    public static int longestSubarray(int[] nums) {
        int n=nums.length;
        int l=0;
        int zeroes=0;
        int maxL=0;

        for(int r=0;r<n;r++){
            if(nums[r] ==0) zeroes++;
            
            while(zeroes >1){
               if(nums[l]==0) zeroes--;
               l++;
            }
            maxL=Math.max(maxL, r -l);

        }
        return maxL;
    }

}


