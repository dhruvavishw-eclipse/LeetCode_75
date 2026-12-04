import java.util.*;
public class _61_LC_198_House_Robber {
    public static void main(String RCB []){
       int[] nums = new int[]{2, 7, 9, 3, 1};

       System.out.println(rob(nums)); // 12
    }
   
     public static int rob(int[] nums) {
        int n=nums.length;
        int []dp=new int [n];
        Arrays.fill(dp,-1);
        return loot(0,dp,nums);
    }


    public static int loot(int idx,int dp [],int nums []){
        if(idx>=nums.length) return 0;
        if(dp[idx] !=-1) return dp[idx];
        int skip= loot(idx +1, dp, nums);
        int pick= nums[idx] + loot(idx +2,dp, nums);
        return dp[idx]=Math.max(skip,pick);
    }


}

