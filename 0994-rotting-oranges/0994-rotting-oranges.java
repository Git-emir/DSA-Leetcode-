class Pair {
    int row;
    int col;
    int tm;

    Pair(int row, int col, int tm) {
        this.row = row;
        this.col = col;
        this.tm = tm;
    }
}

class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        int[][] vis = new int[n][m];
        int freshcnt = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 2) {
                    q.offer(new Pair(i, j, 0));
                } else {
                    vis[i][j] = 0;
                }
                if (grid[i][j] == 1) {
                    freshcnt++;
                }
            }
        }
        int time = 0;
        int cnt = 0;
        int[] dr = { 0, -1, 0, 1 };
        int[] dc = { 1, 0, -1, 0 };
        while (!q.isEmpty()) {
            int r = q.peek().row;
            int c = q.peek().col;
            int t = q.peek().tm;
            time = Math.max(time, t);
            q.remove();
            for (int i = 0; i < 4; i++) {
                int cr = r + dr[i];
                int cc = c + dc[i];
                if (cr >= 0 && cr < n && cc >= 0 && cc < m && grid[cr][cc] == 1 && vis[cr][cc] == 0) {
                    q.offer(new Pair(cr, cc, time + 1));
                    vis[cr][cc] = 2;
                    cnt++;

                }

            }
        }
        if (cnt != freshcnt) {
            return -1;
        }
        return time;
    }
}