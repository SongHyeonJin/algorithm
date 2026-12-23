import java.util.*;

class Solution {
    public int solution(int[][] board, int[] moves) {
        Deque<Integer> basket = new ArrayDeque<>();
        int poppedCount = 0;

        for (int move : moves) {
            int doll = pickDoll(board, move - 1);
            if (doll == 0) {
                continue;
            }

            if (!basket.isEmpty() && basket.peekLast() == doll) {
                basket.pollLast();
                poppedCount += 2;
            } else {
                basket.addLast(doll);
            }
        }

        return poppedCount;
    }

    private int pickDoll(int[][] board, int column) {
        for (int row = 0; row < board.length; row++) {
            int doll = board[row][column];
            if (doll != 0) {
                board[row][column] = 0;
                return doll;
            }
        }
        return 0;
    }
}