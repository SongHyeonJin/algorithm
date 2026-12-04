import java.util.*;

class Solution {
    public int solution(int[] cards) {
        int n = cards.length;
        boolean[] visited = new boolean[n];
        List<Integer> cycleSizes = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (visited[i]) {
                continue;
            }

            int current = i;
            int size = 0;

            while (!visited[current]) {
                visited[current] = true;
                size++;
                current = cards[current] - 1;
            }

            cycleSizes.add(size);
        }
        
        if (cycleSizes.size() < 2) {
            return 0;
        }

        cycleSizes.sort(Collections.reverseOrder());
        return cycleSizes.get(0) * cycleSizes.get(1);
    }
}