import java.util.*;
public class _24_LC_2390_Removing_Stars_From_a_String {
    public static void main(String RCB []){
      String s = "leet**cod*e";

      System.out.println(removeStars(s));  //  lecoe
    }

   
    public static String removeStars(String s) {
        StringBuilder sb=new StringBuilder(s);
        int n=s.length();
        Stack<Character> st=new Stack<>();
       

        for(int i=0;i<n;i++){
            if(sb.charAt(i) !='*'){
                st.push(sb.charAt(i));
            }
            else if(sb.charAt(i) =='*') {
                st.pop();
            }
        }
       int m=st.size();
      Stack<Character> temp=new Stack<>();
      StringBuilder ans=new StringBuilder();
      for(int i=0;i<m;i++){
         temp.push(st.pop());
       
      }
      for(int i=0;i<m;i++){
              ans.append(temp.pop());
      }
      return ans.toString();
        
    }

    
    public static String removeStarsBYChatGPT(String s) {
    //  In this we can use only SB as a Stack
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch != '*') {
                sb.append(ch); // Here append as .push()
            } 
            else {
                sb.deleteCharAt(sb.length() - 1); // This is used as pop();
            }
        }

        return sb.toString();
    }


}


