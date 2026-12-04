import java.util.*;
public class _25_LC_735_Asteroid_Collision {
    public static void main(String RCB []){
       int[] asteroids = new int[]{10, 2, -5};

       System.out.println(asteroidCollision(asteroids));   // [10]
    }
     

    public static int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st=new Stack<>();

        for(int a: asteroids){     
            while(!st.empty() && a< 0 && st.peek() >0){
               int sum= a+ st.peek();

               if(sum <0) st.pop();  // When st.top(Negative) won 

               else if(sum > 0) a=0; // when Positive won

               else {  // When both are same size and both destroy each other
                st.pop();
                a=0;
               }
            }
               if(a !=0) st.push(a);
        }
        
        int n=st.size();
        int ans []=new int [n];
        int i=n-1;
        while(!st.empty()){
           ans[i]=st.peek();
           st.pop();
           i--;
        }
        return ans;
    }

}



