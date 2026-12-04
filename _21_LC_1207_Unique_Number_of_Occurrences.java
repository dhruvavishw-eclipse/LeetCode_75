import java.util.*;
public class _21_LC_1207_Unique_Number_of_Occurrences {
    public static void main(String RCB []){
        int[] arr = new int[]{1, 2, 2, 1, 1, 3};

        System.out.println(uniqueOccurrences(arr));  // true 
    }
    
    public static boolean uniqueOccurrences(int[] arr) {
        int n=arr.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        HashSet<Integer> hs=new HashSet<>();

        for(int i=0;i<n;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0) +1);
        }

        for(int ele : map.values()){
            if(!hs.add(ele)){  // HashSet.add() returns false when the value is already present.
                return false;  // For more inquiry check this if statement on any LLM
            }
        }

       return true;
    }

}



