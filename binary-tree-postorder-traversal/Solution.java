/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        tra(root,list);
        return list;
    }
        void tra(TreeNode root, List<Integer> list){
            if(root == null){
                return ;
            }
            tra(root.left,list);
            tra(root.right,list);
            list.add(root.val);
        }
    }
