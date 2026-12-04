import java.util.*;
public class _53_LC_374_Guess_Number_Higher_or_Lower {
    public static void main(String RCB []){

    }



     public static class Solution extends GuessGame {
    public int guessNumber(int n) {
        int l=1;
        int r=n;

        while(l<=r){
            int guessNo= l + (r-l)/2;
            int val=guess(guessNo);
            if(val==0) return guessNo;
            else if( val ==-1) r= guessNo -1;
            else l=guessNo +1;
        }
        return -1;
    }
}


