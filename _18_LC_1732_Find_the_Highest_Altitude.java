import java.util.*;
public class _18_LC_1732_Find_the_Highest_Altitude {
    public static void main(String RCB []){
         int[] gain = new int[]{-5, 1, 5, 0, -7};


         System.out.println(largestAltitude(gain));  // 1
    }
    

    public static int largestAltitude(int[] gain) {
     int curr=0;
     int highest=0;

     for(int ele : gain){
         curr+=ele;
         highest =Math.max(curr,highest);
     }
     return highest;
    }

}



