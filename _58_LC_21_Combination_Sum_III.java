import java.util.*;
public class _58_LC_21_Combination_Sum_III {
    
    public static void main(String RCB []){
       int k = 3;
       int n = 7;



       System.out.println(combinationSum3(k, n));  // [[1, 2, 4]]
    }
   

    public static List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();

        solve(1,0, n, k, temp, ans);

        return ans;
    }

   public static void solve(int start,int sum, int n , int k, List<Integer> temp,  List<List<Integer>> ans){
           if(temp.size() ==k && sum==n){
             ans.add(new ArrayList<>( temp));
             return;
           }

           for(int i=start;i<=9;i++){
             if( sum + i > n) break;
             temp.add(i);
             solve(i +1, sum+i,n,k,temp,ans);
             temp.remove(temp.size()-1);
           }
   }

}


