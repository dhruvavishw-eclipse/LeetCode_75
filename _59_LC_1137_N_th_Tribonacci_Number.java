import java.util.*;
public class _59_LC_1137_N_th_Tribonacci_Number {
    public static void main(String RCB []){
       int n = 25;

       System.out.println(tribonacci(n));  //  1389537
    }

    public static int tribonacci(int n) {
        int dp []=new int [n+1];
        return tri(n,dp);
    }
    
    public static int tri(int n, int dp []){
        if(n<=1) return n;
        if(n==2) return 1;
        if(dp[n] !=0) return dp[n];
        return dp[n]= tri(n-3,dp) + tri(n-2,dp)+ tri(n-1,dp);
    }

}


