import java.util.*;

import javax.swing.tree.TreeNode;
public class _36_LC_437_Path_Sum_III {

    public  class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode() {}
      TreeNode(int val) { this.val = val; }
      TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
          this.left = left;
          this.right = right;
      }
    }

    public static void main(String RCB []){

    }
    
    public static int pathSum(TreeNode root, int targetSum){
        if(root==null) return 0;
        int count =sum(root,targetSum);

        count+=pathSum(root.left,targetSum); 
        count+= pathSum(root.right,targetSum);
        return count;
           
     }

     public static int sum(TreeNode root, long targetSum){
        if(root==null) return 0;
         int count=0;
        if((long)root.val==targetSum) count++;

        return count + sum(root.left,targetSum-(long)root.val) + sum(root.right,targetSum -(long) root.val);
     }

    
     

    public int pathSumMap(TreeNode root, int targetSum) {

        HashMap<Long, Integer> map = new HashMap<>();

        // Empty prefix sum
        map.put(0L, 1);

        return dfs(root, 0L, targetSum, map);
    }

    public int dfs(TreeNode root, long currSum,
                   int targetSum, HashMap<Long, Integer> map) {

        if (root == null) return 0;

        // Calculate current prefix sum
        currSum += root.val;

        // Check how many previous prefix sums
        // can form the target sum
        int count = map.getOrDefault(currSum - targetSum, 0);

        // Store current prefix sum
        map.put(currSum, map.getOrDefault(currSum, 0) + 1);

        // Explore left and right subtrees
        count += dfs(root.left, currSum, targetSum, map);
        count += dfs(root.right, currSum, targetSum, map);

        // Backtracking: remove current prefix sum
        map.put(currSum, map.get(currSum) - 1);

        return count;
    }
}



