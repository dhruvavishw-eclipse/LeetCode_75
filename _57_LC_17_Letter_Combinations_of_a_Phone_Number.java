import java.util.*;
public class _57_LC_17_Letter_Combinations_of_a_Phone_Number {
    public static void main(String RCB []){
        String digits = "23";


        System.out.println(letterCombinations(digits));  // [ad, ae, af, bd, be, bf, cd, ce, cf]
    }

      public static List<String> letterCombinations(String digits) {
        List<String> result =new ArrayList<>();
        int n=digits.length();
        if(n==0) return result;


        HashMap<Character,String> hm=new HashMap<>();
        hm.put('2',"abc");
        hm.put('3',"def");
        hm.put('4',"ghi");
        hm.put('5',"jkl");
        hm.put('6',"mno");
        hm.put('7',"pqrs");
        hm.put('8',"tuv");
        hm.put('9',"wxyz");
        
        String temp="";

         letter(0,temp,digits,hm,result);
         return result;
    }
    

    public static void letter(int idx, String temp, String digits,HashMap<Character, String> hm, List<String> result) {
   
              if(idx == digits.length()) {
                 result.add(temp);
                 return;
              }

          char ch = digits.charAt(idx);
          String str = hm.get(ch);

    for(int i = 0; i < str.length(); i++) {

        temp = temp + str.charAt(i);

        letter(idx + 1, temp, digits, hm, result);

        temp = temp.substring(0, temp.length() - 1);
    }
}

}


