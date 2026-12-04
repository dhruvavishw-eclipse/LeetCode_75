import java.util.*;
public class _26_LC_394_Decode_String {
    public static void main(String RCB []){
        String s = "2[abc]3[cd]ef";


        System.out.println(decodeString(s)); //  abcabccdcdcdef
    }

    public static String decodeString(String s) {

        Stack<Integer> si = new Stack<>();
        Stack<String> ss = new Stack<>();

        String currS = "";
        int k = 0;

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                k = k * 10 + (ch - '0');
            }

            else if (ch == '[') {

                si.push(k);
                ss.push(currS);

                k = 0;
                currS = "";

            }

            else if (ch == ']') {

                int repeat = si.pop();
                String prev = ss.pop();

                StringBuilder temp = new StringBuilder();

                for (int i = 0; i < repeat; i++) {
                    temp.append(currS);
                }

                currS = prev + temp.toString();

            }

            else {

                currS += ch;

            }
        }

        return currS;
    }

}



