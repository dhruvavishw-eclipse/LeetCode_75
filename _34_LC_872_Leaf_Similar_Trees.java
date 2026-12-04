import java.util.*;

import javax.swing.tree.TreeNode;
public class _34_LC_872_Leaf_Similar_Trees {
      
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
    
    public static boolean leafSimilar(TreeNode root1, TreeNode root2){
        ArrayList<Integer> arr1=new ArrayList<>();
        ArrayList<Integer> arr2=new ArrayList<>();

        preorder(root1,arr1);
        preorder(root2,arr2);
         
         return arr1.equals(arr2);
     }

     public static void preorder(TreeNode root,ArrayList<Integer> arr){
        if(root==null) return;

        if(root.left == null && root.right == null){
            arr.add(root.val);
            return;
        }

        preorder(root.left,arr);
        preorder(root.right,arr);
     }


     
     // public boolean leafSimilar(TreeNode root1, TreeNode root2) {
    //     StringBuilder s1=new StringBuilder ();
    //     StringBuilder s2=new StringBuilder();

    //     inorder(root1,s1);
    //     inorder(root2,s2);

    //    return s1.toString().equals(s2.toString());
    // }

    // public static void inorder(TreeNode root, StringBuilder s){
    //     if(root==null) return;
    //     if(root.left==null && root.right==null) {
    //         s.append(root.val).append(",");
    //         return;
    //     }

    //     inorder(root.left,s);
    //     inorder(root.right,s);
    // }



}


