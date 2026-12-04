import java.util.*;
public class _15_LC_1456_Maximum_Number_of_Vowels_in_a_Substring_of_Given_Length {
    public static void main(String RCB []){
       String s = "leetcode";
       int k = 3;    

       System.out.println(maxVowels(s, k));  // 2
    }
    
    public static int maxVowels(String s, int k) {
        int n=s.length();
        int currV=0;
        int maxV=0;
        for(int i=0;i<k;i++){
             if(s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u'){
                currV++;
             }
        }
        maxV=currV;

        for(int i=k;i<n;i++){
            
            if(s.charAt(i -k) == 'a' || s.charAt(i -k) == 'e' || s.charAt(i -k) == 'i' || s.charAt(i -k) == 'o' || s.charAt(i -k) == 'u'){
                currV --;  // To Bypass overlap condition because of previously calculated "currV"
             }

            if(s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u'){
                currV++;
             }
              maxV=Math.max(currV,maxV);
        }

        return maxV;

    }

}
