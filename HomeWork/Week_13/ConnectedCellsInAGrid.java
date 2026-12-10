package HomeWork.Week_13;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class ConnectedCellsInAGrid {

    static class Cell {
        public int r, c;

        public Cell(int i, int j) {
            r = i;
            c = j;
        }
    }

    static int[][] grid;
    static boolean[][] visited;
    static int N, M;

    static int count_connected(int row, int col) {
        if (row < 0 || row >= N || col < 0 || col >= M || grid[row][col] == 0 || visited[row][col]) {
            return 0;
        }

        int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dc = {-1, 0, 1, -1, 1, -1, 0, 1};

        int cnt = 0;
        Queue<Cell> queue = new ArrayDeque<>();
        visited[row][col] = true;
        queue.add(new Cell(row, col));

        while (!queue.isEmpty()) {
            Cell current = queue.poll();
            cnt++;

            for (int d = 0; d < 8; d++) {
                int nr = current.r + dr[d];
                int nc = current.c + dc[d];
                if (nr >= 0 && nr < N && nc >= 0 && nc < M && grid[nr][nc] == 1 && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    queue.add(new Cell(nr, nc));
                }
            }
        }

        return cnt;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        N = scanner.nextInt();
        M = scanner.nextInt();
        grid = new int[N][M];
        visited = new boolean[N][M];
        for (int i = 0; i < N; ++i) {
            for (int j = 0; j < M; ++j) {
                grid[i][j] = scanner.nextInt();
                visited[i][j] = false;
            }
        }
        int max = 0;
        for (int i = 0; i < N; ++i) {
            for (int j = 0; j < M; ++j) {
                if (grid[i][j] == 0 || visited[i][j]) {
                    continue;
                }
                int cnt = count_connected(i, j);
                if (max < cnt) {
                    max = cnt;
                }
            }
        }

        System.out.println(max);
        scanner.close();
    }
}
