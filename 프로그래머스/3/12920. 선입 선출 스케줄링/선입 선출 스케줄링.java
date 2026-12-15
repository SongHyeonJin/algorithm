class Solution {
    public int solution(int n, int[] cores) {
        int m = cores.length;
        if (n <= m) {
            return n;
        }

        int maxCoreTime = 0;
        for (int c : cores) {
            if (c > maxCoreTime) {
                maxCoreTime = c;
            }
        }

        long left = 1L;
        long right = (long) maxCoreTime * n;
        long targetTime = right;
        
        while (left <= right) {
            long mid = left + (right - left) / 2;
            long completed = countStartedJobs(cores, mid);

            if (completed >= n) {
                targetTime = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        
        long prevJobs = countStartedJobs(cores, targetTime - 1);
        long remaining = n - prevJobs;

        for (int i = 0; i < m; i++) {
            if (targetTime % cores[i] == 0) {
                remaining--;
                if (remaining == 0) {
                    return i + 1;
                }
            }
        }

        return -1;
    }

    private long countStartedJobs(int[] cores, long time) {
        if (time < 0) {
            return 0L;
        }
        long count = cores.length;
        for (int c : cores) {
            count += time / c;
        }
        return count;
    }
}