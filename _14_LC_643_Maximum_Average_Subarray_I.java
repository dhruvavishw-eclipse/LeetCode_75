import java.util.*;
public class _14_LC_643_Maximum_Average_Subarray_I {
    public static void main(String RCB []){
         int[] nums = new int[]{1, 12, -5, -6, 50, 3};
         int k = 4;


         System.out.println(findMaxAverage(nums, k));  //
    }
    
    public static double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
        double ans =0.0;
        int maxSum=0;
        int currSum=0;
        for(int i=0;i<k;i++ ){
            currSum += nums[i];
        }
         maxSum=currSum;

        for(int i=k;i<n;i++){
           currSum += nums[i] - nums[i-k];  //To Bypass overlap condition because of previously calculated "currSum"
           maxSum=Math.max(currSum,maxSum);
        }
        return (double) maxSum /k;
    }
      
}



