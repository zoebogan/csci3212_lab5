/* Uses a helper function for recursion after adding the 
   node value to the result list.

   Time complexity is O(n) because each node is visited once.
   Space complexity is O(n) because each result node is stored in a list.
*/

public class Solution144 {
    class Solution {
        public List<Integer> preorderTraversal(TreeNode root) {
            List<Integer> res = new ArrayList<>();
            preorder(root, res);
            return res;
        }
        public void preorder(TreeNode root, List<Integer> res) {
            if (root == null) return;
            res.add(root.val);
            preorder(root.left, res);
            preorder(root.right, res);
        }
    }
}