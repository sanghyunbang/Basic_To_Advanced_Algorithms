// https://leetcode.com/problems/delete-node-in-a-bst/description/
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
    TreeNode root;
    int key;
    TreeNode parent;

    public TreeNode deleteNode(TreeNode root, int key) {
        this.root = root;
        this.key = key;

        TreeNode addr = find(root);
        if (addr == null) return root;
        if (addr == root && isLeaf(addr)) return null;

        toLeafAndCut(addr);

        return root;

    }

    public void toLeafAndCut(TreeNode node) {
        
        if(isLeaf(node)) {

            if(this.parent.left != null && this.parent.left.val == key) {
                this.parent.left = null;
            } 

            if(this.parent.right != null && this.parent.right.val == key) {
                this.parent.right = null;
            }
            return;
        }

        if (!isLeaf(node)) {
            TreeNode sw = swap(node);
            toLeafAndCut(sw);
        }
    }

    public TreeNode find(TreeNode node) {
        if (node == null) {
            return null;
        }

        if (node.val == key) {
            return node;
        }
        this.parent = node;   // 여기: 내가 찾는 노드가 아니니, 내려가기 전에 나를 기억

        if (key < node.val) {
            return find(node.left);
        } else {
            return find(node.right);
        }
    }

    public boolean isLeaf(TreeNode node) {

        if (node.left == null && node.right == null) {
            return true;
        } else {
            return false;
        }

    }

    public TreeNode swap(TreeNode node) {
        // 오른쪽이 있으면: 오른쪽에서 가장 작은 값
        if (node.right != null) {
            TreeNode p = node;
            TreeNode target = node.right;
            while (target.left != null) {
                p = target;
                target = target.left;
            }

            int tmp = node.val;
            node.val = target.val;
            target.val = tmp;
            this.parent = p;
            return target;
        }

        // 왼쪽만 있으면: 왼쪽에서 가장 큰 값
        if (node.left != null) {
            TreeNode p = node;
            TreeNode target = node.left;
            while (target.right != null) {
                p = target;
                target = target.right;
            }

            int tmp = node.val;
            node.val = target.val;
            target.val = tmp;
            this.parent = p;
            return target;
        }
        return node;
    }
}
