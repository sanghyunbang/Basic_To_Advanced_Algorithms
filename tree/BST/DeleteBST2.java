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
        // 1. 지울 노드를 찾기
        TreeNode parent = null, cur = root;
        while (cur != null && cur.val != key) {
            // 여기 내려 왔다는 의미는, 현재(cur)가 해당 글자가 아니고
            // 그래서 root보다 아래라는 의미이므로 현재 cur를 부모로 일단 넣음
            parent = cur;

            // cur는 key와의 비교를 통해서 왼쪽으로 가거나 오른쪽으로
            // key가 cur보다 작으면 왼쪽 자식으로 내려가고, 아니면 오른쪽 자식으로
            cur = key < cur.val ? cur.left : cur.right;

            // 만약에 key에 해당하는 값을 찾았으면 이제 cur.val == key이므로 while안으로 못들어옴
            // 만약에 끝까지 못찾았으면  -> parent는 root나 그 이하가 되는데 cur.val이 key랑 여전히 다름
            // 만약에 처음에 바로 찾았으면 : 이 while문 실행을 못함 -> parent가 null
        }

        // 여기까지 나왔는데 cur.val이 key가 아니면 못찾은거, null일 거임
        // if ( cur.val != key ) return root; // 그러면 삭제할 것 없으므로 그대로 -> nullexception 났음
        if (cur == null)  return root;

        TreeNode repl; // cur 자리를 replace할 노드
        // cur의 상태에 따라서 cur를 지우고 아래에 있는 노드를 어떻게 대해야 하는지가 달라짐.
        // 1) cur의 아래에 자식이 없거나 오른쪽만 있는 경우
        if( cur.left == null ) repl = cur.right; // right이 null인 경우까지 아우름
        // 2) cur 아래에 왼쪽 자식만 있는 경우
        else if ( cur.right == null ) repl = cur.left; 
        // 3) cur 아래에 왼쪽과 오른쪽 자식 모두 있는 경우
        else {
            // 여기서 왼쪽 자식 중 가장 큰 수나, 오른쪽 자식 중 가장 작은 수를 찾아서 repl에 넣으면 됨
            // 나눈 후자를 택함
            // 우선은 오른쪽으로 대체할 s는 오른쪽으로 한칸. 그 부모값을 저장해둬야 sp로
            TreeNode sp = cur, s = cur.right;

            // 이제 오른쪽 서브트리에서 가장 왼쪽을 찾아야 함
            while ( s.left != null ){
                sp = s; // 부모를 s로 일단 바꿈
                s = s.left; // 그리고 s는 자기 왼쪽으로 더 작은 값을 넣음
            }

            // (!) 바로 오른쪽에서 내려가지 않고 거기서 끝나머릴 수도 있기 때문에 경우를 나눠야 함
            if (sp != cur) {
                // 여기까지 왔으면 이제 cur의 오른쪽 중 가장 작은 값이 됨.
                // 여기에서 부터 이제 연결을 다르게 이어야 함.
                // 우선 s의 부모와 sp 가 sp (왼쪽)-> s 으로 되어 있을 건데 이걸 방향을 바꿔야 함
                // s (오른쪽)-> sp가 되어야 함

                // 이를 위해서 sp 왼쪽 -> s를 끊어야 하는데, 이를 위한 방법에 s의 오른쪽 자식을 넘기는 것임
                // s의 오른쪽이 null인 경우라면 마찬가지로 자연스럽게 연결이 끊기는거라 상관 없음
                sp.left = s.right;

                // 이제 sp와 s의 연결은 끊김

                // 이제 s는 cur을 대체해야 함
                s.right = cur.right;
            }
            // 이건 sp 가 cur인와 무관하게
            s.left = cur.left;
            repl = s;
        } 

        cur.left = cur.right = null; // cur 다 빼버리기
        if (parent == null) return repl; 
        if (parent.left == cur) parent.left = repl;
        else parent.right = repl;
        return root;
    }
}
