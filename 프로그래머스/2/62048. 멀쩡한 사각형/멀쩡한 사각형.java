class Solution {
    public long solution(int w, int h) {
        long g = gcd(w, h);

        return (long) w * h - ((long) w + h - g);
    }

    private long gcd(long a, long b) {
        while (b != 0L) {
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}