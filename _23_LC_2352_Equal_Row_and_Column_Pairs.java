import java.util.*;
public class _23_LC_2352_Equal_Row_and_Column_Pairs {
    public static void main(String RCB []){
        
        int[][] grid = new int[][]{{3, 1, 2, 2}, {1, 4, 4, 5}, {2, 4, 2, 2}, {2, 4, 2, 2}};

        System.out.println(equalPairs(grid));  // 3
    }
    

    public static int equalPairs(int[][] grid) {
        int n = grid.length;
        HashMap<List<Integer>, Integer> map = new HashMap<>();
        // Step 1: Store all rows in HashMap
        for (int i = 0; i < n; i++) {
            List<Integer> row = new ArrayList<>();

            for (int j = 0; j < n; j++) {
                row.add(grid[i][j]);
            }
            map.put(row, map.getOrDefault(row, 0) + 1);
        }

        // Step 2: Construct columns and check HashMap
        int count = 0;
        for (int j = 0; j < n; j++) {
            List<Integer> col = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                col.add(grid[i][j]);
            }
            count += map.getOrDefault(col, 0);
        }
        return count;
    }

}

