public class PredictTheWinner {
    public boolean predictTheWinner(int[] nums) {
        int n = nums.length;
        Integer[][] memo = new Integer[n][n];
        return scoreDiff(nums, 0, n - 1, memo) >= 0;
    }

    private int scoreDiff(int[] nums, int left, int right, Integer[][] memo) {
        if (left == right) {
            return nums[left];
        }
        if (memo[left][right] != null) {
            return memo[left][right];
        }

        int pickLeft = nums[left] - scoreDiff(nums, left + 1, right, memo);
        int pickRight = nums[right] - scoreDiff(nums, left, right - 1, memo);

        memo[left][right] = Math.max(pickLeft, pickRight);
        return memo[left][right];
    }

    public static void main(String[] args) {
        PredictTheWinner obj = new PredictTheWinner();
        System.out.println(obj.predictTheWinner(new int[]{1, 5, 2}));          // false
        System.out.println(obj.predictTheWinner(new int[]{1, 5, 233, 7}));     // true
        System.out.println(obj.predictTheWinner(new int[]{0}));                // true
    }
}