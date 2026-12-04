import java.util.*;

import javax.swing.tree.TreeNode;
public class _35_LC_1448_Count_Good_Nodes_in_Binary_Tree {
     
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

    public static int goodNodes(TreeNode root) {
        if(root==null) return 0;

        return count(root, Integer.MIN_VALUE);
    }

    public static int count(TreeNode root,  int currMax){
        if(root==null) return 0;
        int rootMax=0;
        if(root.val>=currMax){
            rootMax =1;
            currMax=root.val;
        }
        int l= count(root.left, currMax);
        int r= count(root.right, currMax);

        return l + r + rootMax;
    }

}


