import java.util.*;
public class _11_LC_392_Is_Subsequence {
    public static void main(String RCB []){
       String s = "axc";
       String t = "ahbgdc";


       System.out.println(isSubsequence(s, t));  // false
    }
    
    public static boolean isSubsequence(String s, String t) {
        if(s.length()==0) return true;

        int first=0,second=0;
        while(first < s.length() && second < t.length()){
            if(s.charAt(first) == t.charAt(second)) first ++;
            second ++;
        }
        return first == s.length();
    }

}
