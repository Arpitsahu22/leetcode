class Solution {
    public int[][] colorBorder(int[][] grid, int r, int c, int color) {

        int m = grid.length;
        int n = grid[0].length;

        int original = grid[r][c];

        boolean[][] visited = new boolean[m][n];
        boolean[][] border = new boolean[m][n];

        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{r, c});
        visited[r][c] = true;

        int[][] dir = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int row = curr[0];
            int col = curr[1];

            int count = 0;

            for (int i = 0; i < 4; i++) {

                int nr = row + dir[i][0];
                int nc = col + dir[i][1];

                if (nr >= 0 && nr < m && nc >= 0 && nc < n) {

                    if (grid[nr][nc] == original) {

                        count++;

                        if (!visited[nr][nc]) {
                            visited[nr][nc] = true;
                            q.add(new int[]{nr, nc});
                        }
                    }
                }
            }

            if (count < 4) {
                border[row][col] = true;
            }
        }

        // Change color after BFS completes
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (border[i][j]) {
                    grid[i][j] = color;
                }
            }
        }

        return grid;
    }
}