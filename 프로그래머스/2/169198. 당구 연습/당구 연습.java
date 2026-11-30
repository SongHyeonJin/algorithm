class Solution {
    public int[] solution(int m, int n, int startX, int startY, int[][] balls) {
        int[] answer = new int[balls.length];

        for (int i = 0; i < balls.length; i++) {
            int tx = balls[i][0];
            int ty = balls[i][1];
            int minDistSq = Integer.MAX_VALUE;
            
            if (!(startY == ty && startX > tx)) {
                minDistSq = Math.min(minDistSq, distSq(startX, startY, -tx, ty));
            }
            
            if (!(startY == ty && startX < tx)) {
                minDistSq = Math.min(minDistSq, distSq(startX, startY, 2 * m - tx, ty));
            }
            
            if (!(startX == tx && startY > ty)) {
                minDistSq = Math.min(minDistSq, distSq(startX, startY, tx, -ty));
            }
            
            if (!(startX == tx && startY < ty)) {
                minDistSq = Math.min(minDistSq, distSq(startX, startY, tx, 2 * n - ty));
            }

            answer[i] = minDistSq;
        }

        return answer;
    }

    private int distSq(int x1, int y1, int x2, int y2) {
        long dx = (long) x1 - x2;
        long dy = (long) y1 - y2;
        return (int) (dx * dx + dy * dy);
    }
}