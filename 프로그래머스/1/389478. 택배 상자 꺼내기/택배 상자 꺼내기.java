class Solution {
    public int solution(int n, int w, int num) {
        int rows = (n + w - 1) / w;
        int[][] grid = new int[rows][w];

        int box = 1;
        for (int r = 0; r < rows; r++) {
            if (r % 2 == 0) {
                for (int c = 0; c < w && box <= n; c++) {
                    grid[r][c] = box++;
                }
            } else {
                for (int c = w - 1; c >= 0 && box <= n; c--) {
                    grid[r][c] = box++;
                }
            }
        }
        
        int targetRow = -1;
        int targetCol = -1;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < w; c++) {
                if (grid[r][c] == num) {
                    targetRow = r;
                    targetCol = c;
                    break;
                }
            }
        }
        
        int count = 0;
        for (int r = targetRow; r < rows; r++) {
            if (grid[r][targetCol] > 0) {
                count++;
            }
        }

        return count;
    }
}