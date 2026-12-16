class Solution {
    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, -1, 1};

    public int[] solution(int m, int n, int[][] picture) {
        boolean[][] visited = new boolean[m][n];
        int[] queueR = new int[m * n];
        int[] queueC = new int[m * n];

        int numberOfArea = 0;
        int maxSizeOfOneArea = 0;

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int color = picture[r][c];
                if (color == 0 || visited[r][c]) {
                    continue;
                }

                numberOfArea++;
                int areaSize = bfs(r, c, color, m, n, picture, visited, queueR, queueC);
                if (areaSize > maxSizeOfOneArea) {
                    maxSizeOfOneArea = areaSize;
                }
            }
        }

        return new int[]{numberOfArea, maxSizeOfOneArea};
    }

    private int bfs(
            int startR,
            int startC,
            int targetColor,
            int m,
            int n,
            int[][] picture,
            boolean[][] visited,
            int[] queueR,
            int[] queueC
    ) {
        int head = 0;
        int tail = 0;

        visited[startR][startC] = true;
        queueR[tail] = startR;
        queueC[tail] = startC;
        tail++;

        int count = 0;

        while (head < tail) {
            int r = queueR[head];
            int c = queueC[head];
            head++;
            count++;

            for (int d = 0; d < 4; d++) {
                int nr = r + DR[d];
                int nc = c + DC[d];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                    continue;
                }
                if (visited[nr][nc] || picture[nr][nc] != targetColor) {
                    continue;
                }

                visited[nr][nc] = true;
                queueR[tail] = nr;
                queueC[tail] = nc;
                tail++;
            }
        }

        return count;
    }
}