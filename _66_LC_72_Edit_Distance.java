import java.util.*;
public class _66_LC_72_Edit_Distance {
    public static void main(String RCB []){
       String word1 = "intention";
       String word2 = "execution";

       System.out.println(minDistance(word1, word2));
    }
     
    public static int minDistance(String word1, String word2){
         StringBuilder a=new StringBuilder(word1);
         StringBuilder b=new StringBuilder(word2);
         int m=a.length();
         int n=b.length();
         
         int dp[][]=new int [m][n];
         for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
         }

         return md(m-1,n-1,a,b,dp);
    }

    public static int md(int i, int j, StringBuilder a, StringBuilder b, int[][] dp) {
         if(i <0) return j +1;
         if(j <0) return i +1;
         if(dp[i][j]!=-1) return dp[i][j];
         if(a.charAt(i) == b.charAt(j)) return dp[i][j]=md(i-1, j-1, a, b, dp);
         else{
            int delete= md( i-1, j, a, b, dp);
            int insert= md(i, j -1, a, b, dp);
            int replace=md(i-1, j -1, a, b, dp);
            return dp[i][j]= 1+ Math.min(delete,Math.min(insert,replace));
         }
    }

}
