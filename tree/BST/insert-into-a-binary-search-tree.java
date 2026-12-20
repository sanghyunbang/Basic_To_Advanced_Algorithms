// https://leetcode.com/problems/insert-into-a-binary-search-tree/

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
    int val;

    public TreeNode insertIntoBST(TreeNode root, int val) {
        this.val = val;

         // empty root
         // [놓친 부분 2 : root가 null인 경우]
         // [오해 2] : find 안에서 treeNode에다가 new를 하면 treeNode에 새로운 주소 할당임을 놓치고
         // root로 연결된다고 착각
        if (root == null) {
            root = new TreeNode(this.val);
            return root;
        }

        find(root);
        return root;
    }

    public void find(TreeNode treeNode){

        // [놓친 부분 1 예시 : 기운상태]
        // [61, 46, 66, 43, null, null, null, 39]
        // [오해 1] null 만나면 무조건 왼쪽부터 채운다고 잘못 생각

        // non-empty root
        if(this.val < treeNode.val && treeNode.left == null) {
            TreeNode leaf = new TreeNode(this.val);
            treeNode.left = leaf;
            return;
        }

        if(this.val >= treeNode.val && treeNode.right == null) {
            TreeNode leaf = new TreeNode(this.val);
            treeNode.right = leaf;
            return;
        } 

        // go to left node
        if (this.val < treeNode.val) {
            find(treeNode = treeNode.left);
        } else {
            find(treeNode = treeNode.right);
        }

    }
}
