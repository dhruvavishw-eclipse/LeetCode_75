import java.util.*;
public class _54_LC_2300_Successful_Pairs_of_Spells_and_Potions {
    public static void main(String RCB []){
        int[] spells = new int[]{5, 1, 3};
        int[] potions = new int[]{1, 2, 3, 4, 5};
        long success = 7L;

        System.out.println(successfulPairs(spells, potions, success));
    }
    
    public static int[] successfulPairs(int[] spells, int[] potions, long success) {
        int m=spells.length;
        int n=potions.length;

         int ans []=new int [m];
         Arrays.sort(potions);

         for(int i=0;i<m;i++){
            // int count=0;
             int l=0;
             int r=n-1;
             int idx=n;

             while(l<=r){
                int mid= l + (r -l) /2;

                long product=(long) spells[i] * potions[mid];
                
                if(product >= success){
                    idx= mid;
                    r=mid-1;
                }
                else {
                    l= mid +1;
                }
             }
           ans[i]= n-idx;
         }
         return ans;
    }

}


