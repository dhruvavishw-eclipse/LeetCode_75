import java.util.*;
public class _01_LC_1768_Merge_Strings_Alternately {
    public static void main (String RCB []){
       String word1 = "ab";
       String word2 = "pqrs";

       System.out.println(mergeAlternately(word1, word2));  // apbqrs
    }

   
    public static String mergeAlternately(String s1, String s2) {
        // StringBuilder s1=new StringBuilder (word1);
        // StringBuilder s2=new StringBuilder (word2);
        int m=s1.length();
        int n=s2.length();
        StringBuilder ans=new StringBuilder ();

        int i=0, j=0;
        while(i<m || j<n){
           if(i<m){
            ans.append( s1.charAt(i));
            i++;
           }
           if(j<n){
            ans.append(s2.charAt(j));
            j++;
           }
           
        }
       return ans.toString();
    }
 

}
