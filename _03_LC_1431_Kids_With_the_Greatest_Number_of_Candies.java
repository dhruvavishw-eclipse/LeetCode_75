import java.util.*;
public class _03_LC_1431_Kids_With_the_Greatest_Number_of_Candies {
    public static void main(String RCB []){

    }

    
    public static List<Boolean> kidsWithCandies(int[] candies, int extraCandies){
        List<Boolean> ans=new ArrayList<>();

        int max=-1;
        for( int i: candies){
            if(i > max){
                max=i;
            }
        }

        for(int i: candies){
            if( i + extraCandies >=max ){
                ans.add(true);
            }
            else ans.add(false);
        }
        return ans;
  }
      
}

