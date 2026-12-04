import java.util.*;
public class _04_LC_605_Can_Place_Flowers {
    public static void main(String RCB []){
        int[] flowerbed = new int[]{1, 0, 0, 0, 1};
        int n = 2;

        System.out.println(canPlaceFlowers(flowerbed, n));  // False
    }
   
    public static boolean canPlaceFlowers(int[] flowerbed, int n) {
        int m = flowerbed.length;
        int count = 0;
        if (n == 0) return true;
        for (int i = 0; i < m; i++) {
            if (flowerbed[i] == 0 && (i == 0 || flowerbed[i - 1] == 0) &&  (i == m - 1 || flowerbed[i + 1] == 0)) {

                flowerbed[i] = 1;
                count++;

                if (count >= n) return true;
            }
        }
        return false;
    }

}


