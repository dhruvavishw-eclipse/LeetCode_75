import java.util.*;
public class _02_LC_1071_Greatest_Common_Divisor_of_Strings {
    public static void main(String RCB []){
         String str1 = "ABABAB";
         String str2 = "ABAB";

         System.out.println(gcdOfStrings(str1, str2));  // AB
    }
   
    public static String gcdOfStrings(String str1, String str2) {
        int m=str1.length();
        int n=str2.length();
        if(!(str1 + str2).equals(str2 + str1)){
            return "";
        }
        return str1.substring(0, gcd(m,n));
    }

    public static int gcd(int m, int n){
        if(n==0) return m;
        return gcd(n, m % n);
    }

}


