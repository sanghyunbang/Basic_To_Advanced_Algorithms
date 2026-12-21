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
    public TreeNode deleteNode(TreeNode root, int key) {
        this.root = root;
        this.key = key;

    }

    public void toLeaf(TreeNode node) {
        
        while (!isLeaf(node)) {
            
        }
    }

    public TreeNode find(TreeNode node) {
        if (node == null) {
            return null;
        }

        if (node.val == key) {
            return node;
        }

        if (key < node.val) {
            if (treeNode.left == null) {
                return null;
            }
            find(TreeNode.left);
        } else {
            if (treeNode.right == null) {
                return null;
            }
            find(treeNode.right);
        }
    }

    public boolean isLeaf(TreeNode node) {

        if (node.left == null && node.right == null) {
            return true;
        } else {
            return false;
        }

    }

    public void swap(TreeNode node) {
        int v1 = node.val;
        // right first
        if (node.right != null) {
            int rv = node.right.val;
            node.val = rv;
            node.right.val = v1;
            return;
        } else (node.left != null) {
            int lv = node.right.val;
            node.val = lv;
            node.left.val = v1;
            return;
        }
    }
}
