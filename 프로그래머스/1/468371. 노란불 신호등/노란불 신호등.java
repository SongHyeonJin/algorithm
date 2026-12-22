class Solution {

    public int solution(int[][] signals) {
        int maxTime = 1;
        for (int[] signal : signals) {
            int cycle = signal[0] + signal[1] + signal[2];
            maxTime = lcm(maxTime, cycle);
        }

        for (int time = 1; time <= maxTime; time++) {
            if (isAllYellow(signals, time)) {
                return time;
            }
        }
        return -1;
    }

    private boolean isAllYellow(int[][] signals, int time) {
        int zeroBasedTime = time - 1;
        for (int[] signal : signals) {
            int green = signal[0];
            int yellow = signal[1];
            int cycle = green + yellow + signal[2];
            int offset = zeroBasedTime % cycle;

            if (offset < green || offset >= green + yellow) {
                return false;
            }
        }
        return true;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    private int lcm(int a, int b) {
        return (a / gcd(a, b)) * b;
    }
}