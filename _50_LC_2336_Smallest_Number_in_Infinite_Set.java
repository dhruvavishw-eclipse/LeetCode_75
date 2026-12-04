import java.util.*;
public class _50_LC_2336_Smallest_Number_in_Infinite_Set {
     public static void main(String RCB []){
         
     }
    

         static boolean arr[];
    static int i;
    //  static PriorityQueue<Integer> pq;
    //  static int currSmall;
    //  static HashSet<Integer> hs;
    public   _50_LC_2336_Smallest_Number_in_Infinite_Set() {
         arr =new boolean [1001];
         Arrays.fill(arr,true);
         i =1;

    }
    
    public static int popSmallest() {
        int result=i;
        arr[i]=false;

        for(int j= i+1;j<1001;j++){
            if(arr[j]==true){
                i=j;
                break;
            }
        }
        return result;



    }
    
    public static void addBack(int num) {
        arr[num]=true;
        if(num < i){
            i=num;
        }

        //   if(num >= currSmall ||  )
    }


}


