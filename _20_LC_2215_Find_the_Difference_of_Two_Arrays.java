import java.util.*;
public class _20_LC_2215_Find_the_Difference_of_Two_Arrays {
    public static void main(String RCB []){
        int[] nums1 = new int[]{1, 2, 3};
        int[] nums2 = new int[]{2, 4, 6};

        System.out.println(findDifference(nums1, nums2));  // [[1, 3], [4, 6]]

    }
    
    public static List<List<Integer>> findDifference(int[] nums1, int[] nums2) {

        HashSet<Integer> n1=new HashSet<>();
        HashSet<Integer> n2=new HashSet<>();
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp1=new ArrayList<>();
        List<Integer> temp2=new ArrayList<>();

        for(int ele: nums1){
            n1.add(ele);
        }

        for(int ele: nums2){
            n2.add(ele);
        }
        
        for(int ele: n1){
            if(!n2.contains(ele)){
                temp1.add(ele);
            }
        }

        for(int ele: n2){
            if(!n1.contains(ele)){
                temp2.add(ele);
            }
        }

        ans.add(temp1);
        ans.add(temp2);   
       return ans;
    }

}


