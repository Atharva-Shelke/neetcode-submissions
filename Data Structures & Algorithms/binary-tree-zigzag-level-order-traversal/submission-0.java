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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if(root==null){
            return res;
        }
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        int leftToRight = 0;
        while(!q.isEmpty()){
            int lvlSize = q.size();
            int start = 0, end = lvlSize-1;
            int[] lvl = new int[lvlSize];
            while(lvlSize>0){
                TreeNode node = q.poll();
                if(leftToRight==0){
                    lvl[start]=node.val;
                    start++;
                }
                else{
                    lvl[end]=node.val;
                    end--;
                }
                if(node.left!=null){
                    q.offer(node.left);
                }
                if(node.right!=null){
                    q.offer(node.right);
                }
                
                lvlSize--;
            }
            leftToRight = 1 - leftToRight;
            List<Integer> list = new ArrayList<>();
            for(int n:lvl){
                list.add(n);
            }
            res.add(list);
        }
        return res;
    }
}