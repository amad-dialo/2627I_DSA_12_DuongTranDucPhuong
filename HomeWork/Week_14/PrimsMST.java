package HomeWork.Week_14;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class PrimsMST {

    static class Cost implements Comparable<Cost> {
        public int r, v;

        public Cost(int cost, int vertex) {
            r = cost;
            v = vertex;
        }

        @Override
        public int compareTo(Cost c) {
            if (r < c.r) return -1;
            if (r > c.r) return 1;
            if (v < c.v) return -1;
            if (v > c.v) return 1;
            return 0;
        }
    }

    static int n;
    static List<List<Cost>> adj;

    /* Cách 1: Prim dùng hàng ưu tiên nhỏ nhất - O(E log V) */
    static long primPQ(int s) {
        boolean[] visited = new boolean[n + 1];
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        PriorityQueue<Cost> pq = new PriorityQueue<>();

        dist[s] = 0;
        pq.add(new Cost(0, s));
        long total = 0;

        while (!pq.isEmpty()) {
            Cost cur = pq.poll();
            int u = cur.v;
            if (visited[u]) continue;   // bỏ qua bản ghi cũ
            visited[u] = true;
            total += cur.r;

            for (Cost e : adj.get(u)) {
                if (!visited[e.v] && e.r < dist[e.v]) {
                    dist[e.v] = e.r;
                    pq.add(new Cost(e.r, e.v));
                }
            }
        }
        return total;
    }

    /* Cách 2: Prim dùng mảng dist, mỗi bước quét tìm đỉnh nhỏ nhất - O(V^2 + E) */
    static long primArray(int s) {
        boolean[] visited = new boolean[n + 1];
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[s] = 0;
        long total = 0;

        for (int k = 0; k < n; k++) {
            int u = -1;
            for (int i = 1; i <= n; i++)
                if (!visited[i] && dist[i] != Integer.MAX_VALUE && (u == -1 || dist[i] < dist[u]))
                    u = i;
            if (u == -1) break;         // đồ thị không liên thông

            visited[u] = true;
            total += dist[u];

            for (Cost e : adj.get(u))
                if (!visited[e.v] && e.r < dist[e.v])
                    dist[e.v] = e.r;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int m = sc.nextInt();

        adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt(), v = sc.nextInt(), w = sc.nextInt();
            adj.get(u).add(new Cost(w, v));
            adj.get(v).add(new Cost(w, u));
        }
        int s = sc.nextInt();

        System.out.println(primPQ(s));
        // System.out.println(primArray(s));   // cách 2 cho cùng kết quả
    }
}
