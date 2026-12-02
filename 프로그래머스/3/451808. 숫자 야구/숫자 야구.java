import java.util.*;
import java.util.function.Function;

class Solution {
    private static final List<Integer> ALL_VALID_NUMBERS = generateAllCandidates();

    public int solution(int n, Function<Integer, String> submit) {
        List<Integer> candidates = new ArrayList<>(ALL_VALID_NUMBERS);

        while (!candidates.isEmpty()) {
            if (candidates.size() == 1) {
                int onlyOne = candidates.get(0);
                String clue = submit.apply(onlyOne);
                if ("4S 0B".equals(clue)) {
                    return onlyOne;
                }
                candidates.remove(0);
                continue;
            }

            int guess = selectNextGuess(candidates);
            String clue = submit.apply(guess);

            if ("4S 0B".equals(clue)) {
                return guess;
            }

            candidates = filterCandidates(candidates, guess, clue);
        }

        return 0;
    }

    private int selectNextGuess(List<Integer> candidates) {
        if (candidates.size() == ALL_VALID_NUMBERS.size()) {
            return 1234;
        }
        if (candidates.size() == 2) {
            return candidates.get(0);
        }
        
        List<Integer> guessPool;
        if (candidates.size() <= 80) {
            guessPool = ALL_VALID_NUMBERS;
        } else if (candidates.size() <= 400) {
            guessPool = candidates;
        } else {
            guessPool = candidates.subList(0, Math.min(150, candidates.size()));
        }

        int bestGuess = candidates.get(0);
        int bestMaxBucket = Integer.MAX_VALUE;
        boolean bestIsCandidate = false;

        for (int guess : guessPool) {
            Map<String, Integer> freq = new HashMap<>();
            int worstBucket = 0;

            for (int secret : candidates) {
                String res = evaluate(secret, guess);
                int count = freq.getOrDefault(res, 0) + 1;
                freq.put(res, count);
                if (count > worstBucket) {
                    worstBucket = count;
                    if (worstBucket > bestMaxBucket) {
                        break;
                    }
                }
            }

            boolean isCandidate = candidates.contains(guess);
            if (worstBucket < bestMaxBucket
                    || (worstBucket == bestMaxBucket && isCandidate && !bestIsCandidate)) {
                bestMaxBucket = worstBucket;
                bestGuess = guess;
                bestIsCandidate = isCandidate;
            }
        }

        return bestGuess;
    }

    private List<Integer> filterCandidates(List<Integer> candidates, int guess, String clue) {
        List<Integer> filtered = new ArrayList<>();
        for (int candidate : candidates) {
            if (evaluate(candidate, guess).equals(clue)) {
                filtered.add(candidate);
            }
        }
        return filtered;
    }

    private String evaluate(int secret, int guess) {
        int[] s = toDigits(secret);
        int[] g = toDigits(guess);

        int strike = 0;
        int ball = 0;

        for (int i = 0; i < 4; i++) {
            if (s[i] == g[i]) {
                strike++;
            }
        }

        for (int i = 0; i < 4; i++) {
            if (s[i] == g[i]) continue;
            for (int j = 0; j < 4; j++) {
                if (i != j && s[i] == g[j]) {
                    ball++;
                    break;
                }
            }
        }

        return strike + "S " + ball + "B";
    }

    private int[] toDigits(int num) {
        return new int[]{
            num / 1000,
            (num / 100) % 10,
            (num / 10) % 10,
            num % 10
        };
    }

    private static List<Integer> generateAllCandidates() {
        List<Integer> list = new ArrayList<>(3024);
        for (int a = 1; a <= 9; a++) {
            for (int b = 1; b <= 9; b++) {
                if (b == a) continue;
                for (int c = 1; c <= 9; c++) {
                    if (c == a || c == b) continue;
                    for (int d = 1; d <= 9; d++) {
                        if (d == a || d == b || d == c) continue;
                        list.add(a * 1000 + b * 100 + c * 10 + d);
                    }
                }
            }
        }
        return list;
    }
}