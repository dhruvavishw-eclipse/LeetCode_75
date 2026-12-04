import java.util.*;
public class _06_LC_151_Reverse_Words_in_a_String {
    public static void main(String RCB []){
       String s = "the sky is blue";

       System.out.println(reverseWords(s)); // blue is sky the
    }
  
     public static String reverseWords(String s){
      String [] words =s.split(" +");  // ".split" is used for split the string on the basis of space 
      StringBuilder sb=new StringBuilder();
     
      for(int i=words.length-1;i>=0;i--){
         sb.append(words[i]);
         sb.append(" ");
      }
      return sb.toString().trim(); // ".toString" is used for convert SB to String & and ".trim" is used to trim it
   }

}
\


