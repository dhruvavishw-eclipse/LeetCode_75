import java.util.*;
public class _56_LC_875_Koko_Eating_Bananas {
    public static void main(String RCB []){
       int[] piles = new int[]{30, 11, 23, 4, 20};
       int h = 5;

       System.out.println(minEatingSpeed(piles, h));  // 30
    }
   


    public static int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;

        int l=1;
        int r=0;
        for(int ele: piles){
            r=Math.max(r,ele);
        }

        while(l<r){
            int mid= l + (r -l)/2;
         if(eat(piles, mid, h)) r=mid ;

         else l= mid+1;
        }
        return l;
    }

    public static boolean eat(int [] piles,int mid,int h){
          int actualHours=0;

          for(int ele: piles){
            actualHours += ele/mid;

            if( ele % mid !=0) actualHours ++;
    
          }
          return actualHours <= h;
    }


}
