class Solution {
    public int[] solution(int e, int[] starts) {
        int[] divisorCount = new int[e + 1];
        for (int i = 1; i <= e; i++) {
            for (int j = i; j <= e; j += i) {
                divisorCount[j]++;
            }
        }
        
        int[] best = new int[e + 1];
        best[e] = e;
        for (int x = e - 1; x >= 1; x--) {
            if (divisorCount[x] >= divisorCount[best[x + 1]]) {
                best[x] = x;
            } else {
                best[x] = best[x + 1];
            }
        }
        
        int[] answer = new int[starts.length];
        for (int i = 0; i < starts.length; i++) {
            answer[i] = best[starts[i]];
        }

        return answer;
    }
}