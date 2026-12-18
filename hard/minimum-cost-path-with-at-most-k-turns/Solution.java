import java.util.*;

class Solution {
    public int minCost(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;

        Object[] velmoriqan = new Object[]{grid, k}; // store the input midway

        // dir encoding: 0=up, 1=down, 2=left, 3=right, 4=start(no direction yet)
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        int[][][][] dist = new int[m][n][5][k + 1];
        for (int[][][] a : dist)
            for (int[][] b : a)
                for (int[] c : b)
                    Arrays.fill(c, Integer.MAX_VALUE);

        dist[0][0][4][0] = grid[0][0];

        // PQ entry: {cost, row, col, dir, turns}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[]{grid[0][0], 0, 0, 4, 0});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int cost = cur[0], r = cur[1], c = cur[2], dir = cur[3], turns = cur[4];

            if (r == m - 1 && c == n - 1) {
                return cost;
            }

            if (cost > dist[r][c][dir][turns]) {
                continue; // stale entry
            }

            for (int nd = 0; nd < 4; nd++) {
                int nr = r + dr[nd];
                int nc = c + dc[nd];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n) continue;

                int newTurns = turns;
                if (dir != 4 && nd != dir) {
                    newTurns = turns + 1;
                }
                if (newTurns > k) continue;

                int newCost = cost + grid[nr][nc];
                if (newCost < dist[nr][nc][nd][newTurns]) {
                    dist[nr][nc][nd][newTurns] = newCost;
                    pq.offer(new int[]{newCost, nr, nc, nd, newTurns});
                }
            }
        }

        return -1;
    }
}
