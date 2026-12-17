package HomeWork.Week_14;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class KruskalMST {

    static class Edge implements Comparable<Edge> {
        int u, v, w;

        Edge(int u, int v, int w) {
            this.u = u;
            this.v = v;
            this.w = w;
        }

        @Override
        public int compareTo(Edge e) {
            if (w != e.w) return Integer.compare(w, e.w);
            // cùng trọng số: ưu tiên tổng u + v + w nhỏ hơn (theo đề)
            return Integer.compare(u + v + w, e.u + e.v + e.w);
        }
    }

    /* Union-Find: nén đường đi + hợp theo kích thước */
    static class UnionFind {
        int[] parent, size;

        UnionFind(int n) {
            parent = new int[n + 1];
            size = new int[n + 1];
            for (int i = 0; i <= n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int p) {
            while (p != parent[p]) {
                parent[p] = parent[parent[p]];  // nén đường đi
                p = parent[p];
            }
            return p;
        }

        boolean connected(int p, int q) {
            return find(p) == find(q);
        }

        void union(int p, int q) {
            int rp = find(p), rq = find(q);
            if (rp == rq) return;
            if (size[rp] < size[rq]) {
                parent[rp] = rq;
                size[rq] += size[rp];
            } else {
                parent[rq] = rp;
                size[rp] += size[rq];
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < m; i++)
            edges.add(new Edge(sc.nextInt(), sc.nextInt(), sc.nextInt()));

        Collections.sort(edges);

        UnionFind uf = new UnionFind(n);
        long total = 0;
        int count = 0;
        for (Edge e : edges) {
            if (count == n - 1) break;
            if (!uf.connected(e.u, e.v)) {
                uf.union(e.u, e.v);
                total += e.w;
                count++;
            }
        }
        System.out.println(total);
    }
}
