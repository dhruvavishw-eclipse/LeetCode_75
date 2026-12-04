import java.util.*;
public class _63_LC_62_Unique_Paths {
    public static void main(String RCB []){
       int m = 3;
       int n = 7;

       System.out.println(uniquePaths(m, n));
    }
    
    public static int uniquePaths(int m, int n){
        int dp [][] =new int [m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
        }

        return paths(m-1,n-1,m,n,dp);
    }

    private static int paths(int i,int j,int m, int n, int[][] dp) {
            if(i <0 || j<0) return 0;
            if(i==0 && j==0) return 1;
            if(m==0 || n==0) return dp[i][j]= 1;
            if(dp[i][j]!=-1) return dp[i][j];
            return dp [i][j]= paths(i -1, j, m, n, dp) + paths(i, j -1, m, n, dp);
    }

    
      //    public static int uniquePaths2(int m, int n){
    //     int dp[][]=new int [2][n];
    //     for(int j=0;j<n;j++){
    //       dp[0][j]=1;
    //       dp[1][j]=1;
    //     }

    //     for(int i=1;i<m;i++){

    //         for(int j=1;j<n;j++){
    //          dp[1][j]=dp[1][j-1]+dp[0][j];
    //         }

    //         for(int j=1;j<n;j++){
    //             dp[0][j]=dp[1][j];
    //         }
    //     }
    //     return dp[1][n-1];

    //    }


}


