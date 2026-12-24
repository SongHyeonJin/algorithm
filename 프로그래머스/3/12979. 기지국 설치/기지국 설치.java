class Solution {
    public int solution(int n, int[] stations, int w) {
        int coverage = 2 * w + 1;
        int currentPos = 1;
        int addedStations = 0;

        for (int station : stations) {
            int leftBound = station - w;
            if (currentPos < leftBound) {
                int gap = leftBound - currentPos;
                addedStations += (gap + coverage - 1) / coverage;
            }
            currentPos = station + w + 1;
        }

        if (currentPos <= n) {
            int gap = n - currentPos + 1;
            addedStations += (gap + coverage - 1) / coverage;
        }

        return addedStations;
    }
}