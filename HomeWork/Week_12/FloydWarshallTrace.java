package HomeWork.Week_12;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class FloydWarshallTrace {

    private static final long INF = Long.MAX_VALUE / 4;
    private static final long NEG_INF = Long.MIN_VALUE / 4;

    private final int n;
    private final long[][] dist;
    private final int[][] next;

    public FloydWarshallTrace(int n) {
        this.n = n;
        this.dist = new long[n + 1][n + 1];
        this.next = new int[n + 1][n + 1];

        for (int i = 1; i <= n; i++) {
            Arrays.fill(dist[i], INF);
            Arrays.fill(next[i], -1);
            dist[i][i] = 0;
            next[i][i] = i;
        }
    }

    public void addDirectedEdge(int u, int v, long w) {
        if (w < dist[u][v]) {
            dist[u][v] = w;
            next[u][v] = v;
        }
    }

    public void solve() {
        for (int k = 1; k <= n; k++) {
            for (int i = 1; i <= n; i++) {
                if (dist[i][k] == INF) {
                    continue;
                }
                for (int j = 1; j <= n; j++) {
                    if (dist[k][j] == INF) {
                        continue;
                    }
                    long throughK = dist[i][k] + dist[k][j];
                    if (throughK < dist[i][j]) {
                        dist[i][j] = throughK;
                        next[i][j] = next[i][k];
                    }
                }
            }
        }

        for (int k = 1; k <= n; k++) {
            if (dist[k][k] < 0) {
                for (int i = 1; i <= n; i++) {
                    if (dist[i][k] == INF) {
                        continue;
                    }
                    for (int j = 1; j <= n; j++) {
                        if (dist[k][j] == INF) {
                            continue;
                        }
                        dist[i][j] = NEG_INF;
                        next[i][j] = -1;
                    }
                }
            }
        }
    }

    public long getDistance(int u, int v) {
        return dist[u][v];
    }

    public boolean hasNegativeCycle(int u, int v) {
        return dist[u][v] == NEG_INF;
    }

    public boolean isReachable(int u, int v) {
        return dist[u][v] != INF && dist[u][v] != NEG_INF;
    }

    public List<Integer> tracePath(int u, int v) {
        List<Integer> path = new ArrayList<>();
        if (!isReachable(u, v) || next[u][v] == -1) {
            return path;
        }

        int curr = u;
        path.add(curr);
        while (curr != v) {
            curr = next[curr][v];
            if (curr == -1) {
                return new ArrayList<>();
            }
            path.add(curr);
        }
        return path;
    }

    private static String formatPath(List<Integer> path) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < path.size(); i++) {
            if (i > 0) {
                sb.append(" -> ");
            }
            sb.append(path.get(i));
        }
        return sb.toString();
    }

    private static void printQueryResult(FloydWarshallTrace fw, int u, int v) {
        if (fw.hasNegativeCycle(u, v)) {
            System.out.printf("%d -> %d: -INF (co chu trinh am)%n", u, v);
        } else if (!fw.isReachable(u, v)) {
            System.out.printf("%d -> %d: -1 (khong co duong di)%n", u, v);
        } else {
            List<Integer> path = fw.tracePath(u, v);
            System.out.printf("%d -> %d: dist = %d | path: %s%n",
                    u, v, fw.getDistance(u, v), formatPath(path));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }

        int n = sc.nextInt();
        int m = sc.nextInt();
        FloydWarshallTrace fw = new FloydWarshallTrace(n);

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            long w = sc.nextLong();
            fw.addDirectedEdge(u, v, w);
        }

        fw.solve();

        if (sc.hasNextInt()) {
            int q = sc.nextInt();
            for (int i = 0; i < q; i++) {
                int u = sc.nextInt();
                int v = sc.nextInt();
                printQueryResult(fw, u, v);
            }
        } else {
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= n; j++) {
                    if (i == j) {
                        continue;
                    }
                    printQueryResult(fw, i, j);
                }
            }
        }
    }
}
