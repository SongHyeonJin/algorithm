class Solution {
    private static final int CODE_LENGTH = 5;

    public int solution(int n, int[][] q, int[] ans) {
        int[] queryMasks = new int[q.length];
        for (int i = 0; i < q.length; i++) {
            int mask = 0;
            for (int num : q[i]) {
                mask |= (1 << num);
            }
            queryMasks[i] = mask;
        }

        return countValidCodes(n, 1, 0, 0, queryMasks, ans);
    }

    private int countValidCodes(int maxNum, int startNum, int depth, int candidateMask, int[] queryMasks, int[] ans) {
        if (depth == CODE_LENGTH) {
            for (int i = 0; i < queryMasks.length; i++) {
                if (Integer.bitCount(candidateMask & queryMasks[i]) != ans[i]) {
                    return 0;
                }
            }
            return 1;
        }
        
        if (maxNum - startNum + 1 < CODE_LENGTH - depth) {
            return 0;
        }

        int count = 0;
        for (int num = startNum; num <= maxNum; num++) {
            count += countValidCodes(maxNum, num + 1, depth + 1, candidateMask | (1 << num), queryMasks, ans);
        }
        return count;
    }
}