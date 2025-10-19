/* Use recursion to traverse through each subtree before
   adding the resulting node to the result list.

   Time complexity is O(n) because all nodes are visited once.
   Space complexity is O(n) because in an unbalanced tree the result
   array could hold all n nodes.
*/

public class Solution145 {
    class Solution {
        public List<Integer> postorderTraversal(TreeNode root) {
            List<Integer> res = new ArrayList<>();
            postorder(root, res);
            return res;
        }
        public void postorder(TreeNode root, List<Integer> res) {
            if (root == null) return;
            postorder(root.left, res);
            postorder(root.right, res);
            res.add(root.val);
        }
    }
}