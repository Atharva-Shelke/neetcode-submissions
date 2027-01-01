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
            List<Integer> lvl = new ArrayList<>(Collections.nCopies(lvlSize, 0));

            while(lvlSize>0){
                TreeNode node = q.poll();
                if(leftToRight==0){
                    lvl.set(start,node.val);
                    start++;
                }
                else{
                    lvl.set(end,node.val);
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
            res.add(lvl);
        }
        return res;
    }
}