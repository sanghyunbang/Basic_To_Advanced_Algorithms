// [균형 트리를 만드는 법]
// TreeSet에다가 집어 넣고, TreeSet메서드로 하나를 삭제, 그걸 다시 트리로 만드는 방식
// build 메서드 : Set의 값을 다시 Node로 만드는 과정이 어려움
import java.util.*;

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
    public TreeNode deleteNode(TreeNode root, int key) {
        
        // 0단계 : 예외 거르기
        // root에 값이 아무것도 없는 경우
        if(root == null) {
            return root;
        }

        // 1 단계 : root를 set으로 옮기기
        Set<Integer> set = new TreeSet<>();
        Deque<TreeNode> stack = new ArrayDeque<TreeNode>();
        stack.push(root);

        while(!stack.isEmpty()) {
            TreeNode node = stack.pop();
            set.add(node.val);
            
            if(node.left != null) stack.push(node.left);
            if(node.right != null) stack.push(node.right);
        }

        // 2 단계 : set에서 해당 key 값 지우기
        if (!set.remove(key)) return root; // remove가 true면 지워지는 거라 아래에서 build를 하지만 그게 아니면 그대로

        return build(new ArrayList<>(set), 0, set.size() - 1);

    }

    public TreeNode build(List<Integer> vals, int lo, int hi) {
        // 0단계 : 낮은 값이 없으면 빈자
        if (lo > hi) return null;

        int mid = (lo + hi) >>> 1;

        // 1단계 : 노드 중간값을 넣기 
        TreeNode node = new TreeNode(vals.get(mid));

        // 2단계 : 왼쪽, 오른쪽 넣기 (재귀)
        node.left = build(vals, lo, mid - 1);
        node.right = build(vals, mid + 1, hi);

        return node;
    }
}
