import java.util.*;

import javax.swing.tree.TreeNode;
public class _40_LC_1161_Maximum_Level_Sum_of_a_Binary_Tree {
    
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
     
    // public int maxLevelSum(TreeNode root) {
    //     if(root == null) return 0;

    //     int maxsum=Integer.MIN_VALUE;
    //     int currLevel=1;
    //     int ansLevel=0;


    //     Queue<TreeNode> q=new LinkedList<>();
    //     q.add(root);

    //     while(!q.isEmpty()){
    //        int n=q.size();

    //        int sum=0;

    //        while(n>0){
    //         TreeNode temp=q.peek();
    //         q.remove();

    //         sum+= temp.val;

    //         if(temp.left!=null) q.add(temp.left);
    //         if(temp.right !=null) q.add(temp.right);
    //         n--;
    //        }

    //        if(sum>maxsum){
    //          maxsum=sum;
    //         ansLevel=currLevel;
    //        }
    //        currLevel++;
    //     }
    //     return ansLevel;
    // }




     public int maxLevelSum(TreeNode root) {

        HashMap<Integer, Integer> map = new HashMap<>();

        dfs(root, 1, map);

        int maxSum = Integer.MIN_VALUE;
        int ansLevel = 0;

        for (int level : map.keySet()) {

            if (map.get(level) > maxSum) {
                maxSum = map.get(level);
                ansLevel = level;
            }
        }

        return ansLevel;
    }

    public void dfs(TreeNode root, int level,
                    HashMap<Integer, Integer> map) {

        if (root == null) return;

        map.put(level, map.getOrDefault(level, 0) + root.val);

        dfs(root.left, level + 1, map);
        dfs(root.right, level + 1, map);
    }
    
}

