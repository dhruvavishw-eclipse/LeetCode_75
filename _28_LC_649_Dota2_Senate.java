import java.util.*;
public class _28_LC_649_Dota2_Senate {
  
    public static void main(String RCB []){
        String senate = "RDD";

        System.out.println(predictPartyVictory(senate));  // Dire
    }
   
    public static String predictPartyVictory(String senate) {
      int n = senate.length();

        Queue<Integer> radiant = new LinkedList<>();
        Queue<Integer> dire = new LinkedList<>();

        // Step 1: Store original indices
        for (int i = 0; i < n; i++) {

            if (senate.charAt(i) == 'R') {
                radiant.offer(i);
            } else {
                dire.offer(i);
            }
        }

        // Step 2: Simulate voting
        while (!radiant.isEmpty() && !dire.isEmpty()) {

            int r = radiant.poll();
            int d = dire.poll();

            // Radiant gets to act first
            if (r < d) {
                radiant.offer(r + n);
            }

            // Dire gets to act first
            else {
                dire.offer(d + n);
            }
        }

        // Step 3: Declare winner
        if (radiant.isEmpty()) {
            return "Dire";
        }

        return "Radiant";

    }

}
