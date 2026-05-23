package network_flow.cses.download_speed.v2;

import java.util.*;
import java.util.stream.*;
import java.util.function.*;
import java.io.*;

public class EdmondsKarp {

    static class Edge {
        int to; // 이 간선이 도달하는 정점을 의미

        // [주의!] 반대방향 간선을 정보가 담겨있는 graph.get(to)의 인덱스
        // graph.get(from)이 개념적 의미지만, 역방향이라 to에서 나가는 간선
        int rev;

        // 현재 residual capacity (앞으로 추가로 흘릴 수 있는 양)
        long cap;

        Edge(int to, int rev, long cap) {
            this.to = to;
            this.rev = rev;
            long.cap = cap;
        }
    }

    /* 인스턴스 필드 */
    int n; // 정점 개수
    List<List<Edge>> graph; // 인접 리스트 : graph.get(u) = u에서 나가는 간선들

    /* 생성자 : 정점 개수 n으로 빈 그래프 초기화*/
    public EdmondKarp(int n) {
        this.n = n;
        graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
    }

    /** 간선 추가하기
    * u -> v 방향, 용량 cap 인 간선을 추가
    * 단 하나의 방향성 간선이라도 자료 구조 차원에서는 항상 두개 만들기
    * graph.get(u) 에 : forward = Edge(to = v, rev = ?, cap = cap)
    * graph.get(v) 에 : reverse = Edge(to = u, rev = ?, cap = 0)
    * - forward : "u->v 방향으로 cap 만큼 더 흘릴 수 있음을 의미"
    * - reverse : "v->u 방향으로 0만큼 더 흘릴 수 있음을 의미"(시작은 0)
    * [이해가 어려운 부분 : rev 인덱스 계산]
    * 1) graph.get(u).add(forward) 실행 전에 graph.get(v).size()를 읽게되면
    * -> 그게 곧 v의 인접리스트에 reverse를 추가 했을 때 갖게 될 인덱스임 (0부터 시작이니)
    * -> 왜냐하면 그 다음 줄에서 graph.get(v).add(reverse)를 호출 할 예정
    * 2) 마찬가지로 graph.get(v).add(reverse) 직전에 graph.get(u).size() -1을 읽으면
    * -> forward가 방금 들어갔기 때문에 이게 graph.get(v) (u->v의 반대인 v->u)에서의 인덱스
    **/

    public void addEdge(int u, int v, long cap) {
        // forward 간선 : u -> v
        graph.get(u).add(new Edge(v, graph.get(v).size(), cap));
        graph.get(v).add(new Edge(u, graph.get(u).size() - 1, 0));
    }

    /*
    * [최대 유량 계산하기]
    * s -> t로 흘릴 수 있는 최대 유량을 반환
    * [전략]
    * 1. BFS로 residual graph에서 s -> t 최단 경로(간선 개수 기준) 찾기
    * 2. 못 찾으면 종료. 찾았으면 :
    *   a. 그 경로 위의 최소 residual capacity (bottleneck) 계산
    *   b. 경로를 따라 bottleneck 만큼 흘리기 (정방향 -= bn, 역방향 += bn)
    *   c. totalFlow += bottleneck
    * 3. 1번으로 돌아가기
    */

    public long maxFlow(int s, int t){
        long totalFlow = 0;

        /* BFS 결과 저장용 배열
        * parentNode[v] : BFS 트리에서 v의 부모 정점 (어느 정점에서 v로 왔는가)
        * parendEdge[v] : 그때 사용한 간선이 부모의 인접리스트에서 몇 번째(인덱스)인가
        *
        * 이 두개만 있으면 t -> s까지 경로를 거꾸로 따라가며 복원할 수 있다.
        * v = t
        * while v != s:
        *   u = parentNode[v] // 부모로 한 칸 위 올라가기
        *   e = graph.get(u).get(parentEdge[v]) // 그 때 쓴 간선
        *   v = u // v 업데이트 하기
        */

        int[] parentNode = new int[n];
        int[] parendEdge = new int[n];

        // 메인 루프 : augmenting path가 없을 때까지 반복해보기
        while(true) {

            // step 1 : BFS 시작하기
            // residual graph에서 s로부터 도달 가능한 모든 정점을 탐색하면서,
            // t에 처음 도달한 순간 그 경로가 곧바로 최단 augmenting path
            //
            // parentNode를 -1로 채워두는 건 "아직 방문 안함"의 표시. visit 겸용
            // 단, parentNode[s] = s로 두는건 "s는 방문됨" 표시이자 동시에
            // 경로 복원 루프의 종료 조건인 (v==s)로도 쓰임

            Arrays.fill(parentNode, -1);
            parentNode[s] = s;

            Queue<Integer> queue = new ArrayDeque<>();
            queue.offer(s);

            // BFS 루프
            // 조건 parentNode[t] == -1은 t가 아직 발견 안된 상태일 경우
            // t를 찾자마자 BFS 중단 -> 미세한 최적화 (계속 돌아도 정답은 나옴)
            while(!queue.isEmpty() && parentNode[t] == -1){
                int u = queue.poll();

                // u의 모든 인접 간선들 확인해보기
                for (int i = 0; i < graph.get(u).size(); i++){
                    Edge e = graph.get(u).get(i);

                    // 두 조건을 모두 만족해야 e를 따라갈 수 있음 :
                    // 1) e.to 가 아직 미방문 상태 (parentNode[e.to] == -1)
                    // 2) e.cap > 0 : residual capacity가 양수여야 흘릴 수 있음
                    // e.cap > 0조건이 핵심임: 이게 있어야 residual graph가 표현됨
                    // [방문하고 값 업데이트하는 과정]
                    if (parentNode[e.to] == -1 && e.cap > 0) {
                        parentNode[e.to] = u; // e.to 의 부모는 u
                        parentEdge[e.to] = i; // 그때 쓴 간선은 graph.get(u)의 i번째
                        queue.offer(e.to);
                    }
                }
            }

            // STEP 2 : 종료 조건
            // BFS 후에도 t가 발견이 안 됐다면, 더 이상 augmenting path가 없는 상태
            if (parentNode[t] == -1) break;

            // STEP 3 : 병목 계산하기
            // t -> s로 거꾸로 따라가면서 path 위 모든 간선의 cap 중 최솟값 찾기
            // 이게 이번 회차에 흘릴 수 있는 최대량 한계
            //
            // Long.MAX_VALUE로 초기화
            long bn = Long.MAX_VALUE;
            for (int v = t; v != s; v = parentNode[v]){
                // v의 부모로부터 -> v로 오는 간선을 찾아서 cap을 확인하기
                Edge e = graph.get(parentNode[v]).get(parentEdge[v]);
                bn = Math.min(bn, e.cap);
            }

            // STEP 4 : 경로 따라 흘려보기(augment)
            // 같은 경로를 다시 한 번 거꾸로 흘리면서, 정/역방향 cap을 동시 업데이트
            // 핵심 두 줄:
            // e.cap -= bn <- 정방향 전여용량 감소
            // graph.get(e.to).get(e.rev).cap += bn <- 역방향 잔여용량 증가
            for (int v = t; v != s; v = parentNode[v]){
                Edge e = graph.get(parentNode[v]).get(parentEdge[v]);
                e.cap -= bn;
                graph.get(eo.to).get(e.rev).cap += bn;
            }

            totalFlow += bn;
            // 다시 while 루프 처음으로 돌아가서 새 BFS부터 하기
        }

        return totalFlow;
    }
}
