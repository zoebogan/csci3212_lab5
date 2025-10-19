/* Uses recursion to iterate through the tree using
   inorder traversal.

   Time complexity is O(n) because of the recursive function: T(n) = 2*T(n/2) + 1
   Space complexity worst case is O(n), and average is O(log n)
*/

public class Solution94 {
    class Solution {
        public List<Integer> inorderTraversal(TreeNode root) {
            List<Integer> res = new ArrayList<>();
            inorder(root, res);
            return res;
        }
        public void inorder(TreeNode root, List<Integer> res) {
            if (root != null) {
                inorder(root.left, res);
                res.add(root.val);
                inorder(root.right, res);
            }
        }
    }
}