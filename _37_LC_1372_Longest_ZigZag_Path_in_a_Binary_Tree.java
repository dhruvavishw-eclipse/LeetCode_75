import java.util.*;

import javax.swing.tree.TreeNode;
public class _37_LC_1372_Longest_ZigZag_Path_in_a_Binary_Tree {
    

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
    
    static int max;
    public static int longestZigZag(TreeNode root) {
        max=0;
        if(root==null) return 0;
         zigzag(root , 0,0);
       return max;
    }


    public static void zigzag(TreeNode root, int left, int right){
        if(root==null) return ;
        max=Math.max(max,Math.max(left,right));

        zigzag(root.left, right+1,0);
        zigzag(root.right,0, left +1);
       
    }

}


