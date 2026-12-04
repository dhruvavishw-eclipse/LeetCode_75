import java.util.*;
public class _55_LC_162_Find_Peak_Element {
    public static void main(String RCB []){
       int[] nums = new int[]{1, 2, 1, 3, 5, 6, 4};


       System.out.println(findPeakElement(nums));
    }
    

    public static int findPeakElement(int[] nums) {

       int n=nums.length;
       int l=0;
       int r=n-1;

       while(l<=r){
        int mid= l + (r -l) /2;

          if((mid == 0 || nums[mid] > nums[mid -1]) && (mid == n-1 || nums[mid] > nums[mid +1])) return mid;

          else if (mid < n - 1 && nums[mid] > nums[mid + 1]) {
                r = mid - 1;
          }
          else l=mid +1;
       }

    return -1;
    }

}


