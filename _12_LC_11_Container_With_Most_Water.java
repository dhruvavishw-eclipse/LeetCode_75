import java.util.*;
public class _12_LC_11_Container_With_Most_Water {
    public static void main(String RCB []){
        int[] height = new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7};

        System.out.println(maxArea(height));  // 49
    }
    
    public static int maxArea(int[] height) {
       int n=height.length;
       int l=0;
       int r=n-1;
       int maxWater=0;

       while(l<r){
          int w= r-l;
          int h=Math.min(height[l],height[r]);
          int area= w*h;
          maxWater= Math.max(area, maxWater);

          if(height[l] > height[r]) r--;

          else l++;
       }
       return maxWater;
    }

}


