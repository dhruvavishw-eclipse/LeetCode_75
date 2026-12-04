import java.util.*;

import javax.swing.tree.TreeNode;
public class _41_LC_700_Search_in_a_Binary_Search_Tree {
   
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
   

      public static TreeNode searchBST(TreeNode root, int val){
        if(root==null) return null;
        if(root.val == val) return root;
        if(root.val > val) return searchBST(root.left, val);
        else return searchBST(root.right, val);
      }
 

}

