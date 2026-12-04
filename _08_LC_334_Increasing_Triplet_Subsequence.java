import java.util.*;
public class _08_LC_334_Increasing_Triplet_Subsequence {
    public static void main(String RCB []){
        int[] nums = new int[]{1, 2, 3, 4, 5};

        System.out.println(increasingTriplet(nums));  // true


    }

    public static boolean increasingTriplet(int[] nums) {
        int n=nums.length;
       if( n<3 ) return false;

       int a=Integer.MAX_VALUE;
       int b=Integer.MAX_VALUE;

       for(int i=0;i<n;i++){
        if( nums[i] <= a){
            a=nums[i];
        }
        else if( nums[i]<=b){
            b=nums[i];
        }
        else return true;
       }
       return false;
    }

}


