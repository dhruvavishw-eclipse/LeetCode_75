import java.util.*;

import javax.swing.tree.TreeNode;
public class _39_LC_199_Binary_Tree_Right_Side_View {
    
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

   
    ublic static List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans=new ArrayList<>();

        rsv(root,0, ans);
        return ans;
    }

    public static void rsv(TreeNode root,int level,List<Integer> ans){
        if(root==null) return ;
         if (level == ans.size()) {
            ans.add(root.val);
        }
        
          rsv(root.right, level + 1, ans);

          rsv(root.left, level +1,ans);
       
    }


}
