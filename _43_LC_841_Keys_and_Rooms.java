import java.util.*;
public class _43_LC_841_Keys_and_Rooms {
    public static void main(String RCB []){


      java.util.List<java.util.List<Integer>> rooms = new java.util.ArrayList<>
      (java.util.Arrays.asList
      (new java.util.ArrayList<Integer>
      (java.util.Arrays.asList(1, 3)), 
      new java.util.ArrayList<Integer>
      (java.util.Arrays.asList(3, 0, 1)),
       new java.util.ArrayList<Integer>
       (java.util.Arrays.asList(2)), new java.util.ArrayList<Integer>(java.util.Arrays.asList(0))));



    //    System.out.println(canVisitAllRooms(rooms));   // This one by DFS

    System.out.println(canVisitAllRoomsBFS(rooms));


    }

    
    public static boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n=rooms.size();
        boolean visited []=new boolean[n];
        dfs(rooms,0, visited);

        for( boolean x : visited){
            if(x==false) return false;
        }
        return true;
    }
   
     public static void dfs(List<List<Integer>> rooms, int source, boolean visited [] ){
          visited[source] =true;

          for(int i: rooms.get(source)){
             if(!visited[i]){
                dfs(rooms, i, visited);
             }
          }
     }


   
      public static boolean canVisitAllRoomsBFS(List<List<Integer>> rooms) {
        int n=rooms.size();
        boolean visited []=new boolean[n];
        visited[0]=true;
         Queue<Integer> q= new LinkedList<>();
         q.add(0);
        
         while(q.size()>0){
            int front=q.remove();
            for(int ele:rooms.get(front)){
                if(!visited[ele]){
                    q.add(ele);
                    visited[ele]=true;
                }
            }
         }
         for(boolean flag:visited){
            if(!flag) return false;
         }
         return true;
    } 


}

