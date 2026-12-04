import java.util.*;
public class _05_LC_345_Reverse_Vowels_of_a_String {
    public static void main(String RCB []){
         String s = "IceCreAm";


         System.out.println(reverseVowels(s));  // AceCreIm
    }


    public static String reverseVowels(String s) {
        int start =0;
        int end= s.length() -1;
        char [] ch=s.toCharArray() ;
        while(start < end){

          if(!isVowel(ch[start])) start++;
          else if(!isVowel(ch[end])) end --;
          else {
            char temp= ch[start];
            ch[start]=ch[end];
            ch[end]=temp;
            start ++;
            end--;
          }

        }
        return String.valueOf(ch);

    }

     public static boolean isVowel(char ch){
         if(ch =='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U') return true;

         else return false;
    }
     

}

