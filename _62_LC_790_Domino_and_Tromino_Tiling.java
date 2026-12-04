import java.util.*;
public class _62_LC_790_Domino_and_Tromino_Tiling {
    public static void main(String RCB []){
         int n = 3;

         System.out.println();
    }
     
    static final int MOD = 1000000007;
    public static int numTilings(int n) {
        int dp []=new int [n +1];
        Arrays.fill(dp,-1);

        return ways(n,dp);
    }
    
    public static int ways(int n, int dp[]){
        if(n==0) return 1;
        if(n==1 || n==2) return n;
        if(n==3) return 5;
        if(dp[n]!=-1) return dp[n];
        long ans= 2L* ways(n-1,dp) + ways(n-3,dp); //Using 2L explicitly ensures multiplication happens using long
        return dp[n]= (int)(ans % MOD);
        
    }

    
    public static int numTilings2(int n) {
        int dp []=new int [n +1];
        if(n==1 || n==2) return n;
        dp[1]=1;
        dp[2]=2;
        dp[3]=5;

        for(int i=4;i<=n;i++){
            long ans=2L * dp[i-1] + dp[i-3];
            dp[i]=(int) ( ans % MOD);
        }
        return dp[n];
    }


}



