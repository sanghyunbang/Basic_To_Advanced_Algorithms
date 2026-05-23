package network_flow.cses.download_speed.v1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    static class Edge {
        int to;
        int rev;
        long cap;

        Edge(int to, int rev, long cap) {
            this.to = to;
            this.rev = rev;
            this.cap = cap;
        }
    }

    static class Dinic {
        List<Edge>[] graph;
        int[] level;
        int[] work;

        @SuppressWarnings("unchecked")
        Dinic(int n) {
            graph = new ArrayList[n];
            for (int i = 0; i < n; i++) {
                graph[i] = new ArrayList<>();
            }
            level = new int[n];
            work = new int[n];
        }

        void addEdge(int u, int v, long cap) {
            Edge forward = new Edge(v, graph[v].size(), cap);
            Edge backward = new Edge(u, graph[u].size(), 0);
            graph[u].add(forward);
            graph[v].add(backward);
        }

        boolean bfs(int source, int sink) {
            for (int i = 0; i < level.length; i++) {
                level[i] = -1;
            }

            ArrayDeque<Integer> queue = new ArrayDeque<>();
            level[source] = 0;
            queue.add(source);

            while (!queue.isEmpty()) {
                int cur = queue.poll();
                for (Edge edge : graph[cur]) {
                    if (edge.cap > 0 && level[edge.to] == -1) {
                        level[edge.to] = level[cur] + 1;
                        queue.add(edge.to);
                    }
                }
            }

            return level[sink] != -1;
        }

        long dfs(int cur, int sink, long flow) {
            if (cur == sink) {
                return flow;
            }

            for (int i = work[cur]; i < graph[cur].size(); i++, work[cur]++) {
                Edge edge = graph[cur].get(i);
                if (edge.cap <= 0 || level[edge.to] != level[cur] + 1) {
                    continue;
                }

                long pushed = dfs(edge.to, sink, Math.min(flow, edge.cap));
                if (pushed == 0) {
                    continue;
                }

                edge.cap -= pushed;
                graph[edge.to].get(edge.rev).cap += pushed;
                return pushed;
            }

            return 0;
        }

        long maxFlow(int source, int sink) {
            long total = 0;
            long inf = Long.MAX_VALUE;

            while (bfs(source, sink)) {
                for (int i = 0; i < work.length; i++) {
                    work[i] = 0;
                }

                while (true) {
                    long pushed = dfs(source, sink, inf);
                    if (pushed == 0) {
                        break;
                    }
                    total += pushed;
                }
            }

            return total;
        }
    }

    public static void main(String[] args) throws Exception {
        FastReader reader = new FastReader();
        int n = reader.nextInt();
        int m = reader.nextInt();

        Dinic dinic = new Dinic(n);
        for (int i = 0; i < m; i++) {
            int a = reader.nextInt() - 1;
            int b = reader.nextInt() - 1;
            long c = reader.nextLong();
            dinic.addEdge(a, b, c);
        }

        System.out.println(dinic.maxFlow(0, n - 1));
    }

    static class FastReader {
        private final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        private StringTokenizer st;

        String next() throws IOException {
            while (st == null || !st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) {
                    return null;
                }
                st = new StringTokenizer(line);
            }
            return st.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }

        long nextLong() throws IOException {
            return Long.parseLong(next());
        }
    }
}
