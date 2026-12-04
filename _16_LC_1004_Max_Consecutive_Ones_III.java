import java.util.*;
public class _16_LC_1004_Max_Consecutive_Ones_III {
    public static void main(String RCB []){
       int[] nums = new int[]{1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};
       int k = 2;


       System.out.println(longestOnes(nums, k));  // 6
    }

    public static int longestOnes(int[] nums, int k) {
        int n=nums.length;
        int l=0;
        int zeroes=0;
        int maxL=0;
        for(int r=0;r<n;r++){
            if(nums[r]==0) zeroes++;

            while(zeroes >k){
                if(nums[l]==0) zeroes --;
                l++;
            }
           maxL=Math.max(maxL, r -l +1);
        }
        return maxL;
    }

}

