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
    HashMap<Integer,Integer> map = new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        //hashmap help to find the root position in inorder and to segregate left and right 
        for(int i = 0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return helper(preorder,inorder,0,0,inorder.length-1);
    }
    TreeNode helper(int[] preorder,int[] inorder,int preStart,int inStart,int inEnd){
        //1st node always be the root parent node
        //and 2nd or preorder and 1st or inorder be the left node
       //preStart is the 1st element of preorder ,even after finding the left and right subtree
       if(inStart>inEnd){
           return null;
       }
       int rootVal = preorder[preStart];
       TreeNode root = new TreeNode(rootVal);
       int rootIndex = map.get(rootVal);
       int leftSize = rootIndex-inStart;
        //left subtree
        root.left = helper(preorder,inorder,preStart+1,inStart,rootIndex-1);
        //prestart is current root index in pre order,we skip root and all subtree nodes
        root.right = helper(preorder,inorder,preStart+1+leftSize,rootIndex+1,inEnd);
        return root;
    }
}