class Solution {
    public int solution(int[] diffs, int[] times, long limit) {
        int left = 1;
        int right = 1;
        for (int diff : diffs) {
            if (diff > right) {
                right = diff;
            }
        }

        int answer = right;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (canSolveInLimit(diffs, times, limit, mid)) {
                answer = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return answer;
    }

    private boolean canSolveInLimit(int[] diffs, int[] times, long limit, int level) {
        long totalTime = 0L;
        int n = diffs.length;

        for (int i = 0; i < n; i++) {
            long curTime = times[i];
            int diff = diffs[i];

            if (diff <= level) {
                totalTime += curTime;
            } else {
                long mistakes = diff - level;
                long prevTime = times[i - 1];
                totalTime += (curTime + prevTime) * mistakes + curTime;
            }

            if (totalTime > limit) {
                return false;
            }
        }

        return totalTime <= limit;
    }
}