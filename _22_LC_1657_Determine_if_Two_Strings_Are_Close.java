import java.util.*;
public class _22_LC_1657_Determine_if_Two_Strings_Are_Close {
    public static void main(String RCB []){
        String word1 = "cabbba";
        String word2 = "abbccc"; 

        System.out.println(closeStrings(word1, word2));  // true
    }

    public static boolean closeStrings(String word1, String word2) {
        int n=word1.length();
        int m=word2.length();
        HashSet<Integer> set=new HashSet<>();
        
        if(n !=m) return false;
        
        int ch1 []=new int [26];
        int ch2 []=new int [26];
      
        for(int i=0;i<n;i++){
            ch1[word1.charAt(i) - 'a']++;
            ch2[word2.charAt(i) - 'a']++;
        
        }

        for(int i=0;i<26;i++){
            if( (ch1[i] ==0) != (ch2[i]==0)) return false;
        }

        Arrays.sort(ch1);
        Arrays.sort(ch2);

        return Arrays.equals(ch1,ch2);
         
    }

}


