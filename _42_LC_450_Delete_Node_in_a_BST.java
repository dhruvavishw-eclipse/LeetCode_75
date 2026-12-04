import java.util.*;

import javax.swing.tree.TreeNode;
public class _42_LC_450_Delete_Node_in_a_BST {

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
    
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root==null) return null;

        if(root.val==key) return dn(root);

        TreeNode temp=root;
        while(root!= null){
            if(root.val > key){
                if(root.left != null && root.left.val == key) {
                    root.left=dn(root.left);
                    break;
                }
                else root=root.left;
            }

            else{
                if(root.right !=null && root.right.val == key){
                    root.right= dn(root.right);
                    break;
                }
                else root=root.right;
            }
        }

        return temp;
    }

    
     public static TreeNode dn(TreeNode root){
          if(root.right == null) return root.left;
          else if( root.left == null) return root.right;
          else {
            TreeNode rightC= root.right;
            TreeNode lastRight= findLastRight(root.left);
            lastRight.right= rightC;
            return root.left;
          }
     }

     public static TreeNode findLastRight(TreeNode root){
          if(root.right ==null) return root;
          return findLastRight(root.right);
     }

}



