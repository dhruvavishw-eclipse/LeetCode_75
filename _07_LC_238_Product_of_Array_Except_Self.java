import java.util.*;
public class _07_LC_238_Product_of_Array_Except_Self {
    public static void main(String RCB []){
        int[] nums = new int[]{1, 2, 3, 4};

        System.out.println(productExceptSelf(nums));   // Output: [24,12,8,6]
    }
   
    public static int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int ans []=new int [n];
        int prodL=1;
        int prodR=1;

        for(int i=n-1;i>=0;i--){
            ans[i]=prodR ;
            prodR= prodR * nums[i];
        }

        for(int i=0;i<n;i++){
            ans[i]=prodL * ans[i];
            prodL = prodL * nums[i];
        }
        
        
      return ans;
    }

}



