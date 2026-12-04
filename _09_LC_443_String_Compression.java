import java.util.*;
public class _09_LC_443_String_Compression {
    public static void main(String RCB []){
         char[] chars = new char[]{'a', 'a', 'b', 'b', 'c', 'c', 'c'};

         System.out.println(compress(chars));  // 6
    }
    
    public static int compress(char[] chars) {
        int n= chars.length;
        int idx=0;
        int i=0;
       
        while(i<n){
            char currCh=chars[i];
            int count=0;
           
           while(i <n && currCh==chars[i]){
             count ++;
             i++;
           }
           chars[idx]=currCh;
           idx++;

          if(count>1){
            String str= String.valueOf(count);
            for(int k=0;k<str.length();k++){
                chars[idx]=str.charAt(k);
                idx++;
            }
          }
    

        }
        return idx;
    }
      
}


