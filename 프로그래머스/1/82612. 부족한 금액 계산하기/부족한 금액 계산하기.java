class Solution {
    public long solution(int price, int money, int count) {
        long sumOfMultiplier = (long) count * (count + 1) / 2;
        long totalCost = (long) price * sumOfMultiplier;
        long shortfall = totalCost - money;

        return shortfall > 0 ? shortfall : 0L;
    }
}