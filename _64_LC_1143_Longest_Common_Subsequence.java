import java.util.*;
public class _64_LC_1143_Longest_Common_Subsequence {
    public static void main(String RCB []){
      String text1 = "abcde";
      String text2 = "ace";

      System.out.println(longestCommonSubsequence(text1, text2));
    }

    
     public static int longestCommonSubsequence(String text1, String text2){
          StringBuilder s1=new StringBuilder(text1);
          StringBuilder s2=new StringBuilder(text2);
          int m=s1.length();
          int n=s2.length();

          int dp [][]=new int [m][n];
          for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
          }

          return lcs(m-1,n-1,s1,s2,dp);
     }


     public static int lcs(int i, int j, StringBuilder s1, StringBuilder s2, int[][] dp) {
          if(i <0 || j<0) return 0;
          if(dp[i][j]!=-1) return dp[i][j];
          if(s1.charAt(i) == s2.charAt(j)) return dp[i][j]= 1+ lcs(i -1, j -1, s1, s2, dp);
          else{
             return dp[i][j]=Math.max(lcs(i -1, j, s1, s2, dp), lcs(i, j -1, s1, s2, dp));
          }
     }


}
