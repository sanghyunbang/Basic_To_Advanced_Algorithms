class Solution {
    // 중복 값은 오른쪽에 둔다
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if (root == null) return new TreeNode(val);

        TreeNode node = root;
        while (true) {
            if (val < node.val) {              // 비교는 한 번
                TreeNode next = node.left;     // 읽기도 한 번
                if (next == null) {
                    node.left = new TreeNode(val);
                    return root;
                }
                node = next;
            } else {
                TreeNode next = node.right;
                if (next == null) {
                    node.right = new TreeNode(val);
                    return root;
                }
                node = next;
            }
        }
    }
}
