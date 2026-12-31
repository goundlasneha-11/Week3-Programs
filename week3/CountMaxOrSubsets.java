public class CountMaxOrSubsets {
    private int maxOr = 0;
    private int count = 0;

    public int countMaxOrSubsets(int[] nums) {
        maxOr = 0;
        count = 0;
        for (int num : nums) {
            maxOr |= num;
        }
        dfs(nums, 0, 0);
        return count;
    }

    private void dfs(int[] nums, int index, int currentOr) {
        if (index == nums.length) {
            if (currentOr == maxOr) {
                count++;
            }
            return;
        }

        // Include nums[index]
        dfs(nums, index + 1, currentOr | nums[index]);
        // Exclude nums[index]
        dfs(nums, index + 1, currentOr);
    }

    public static void main(String[] args) {
        CountMaxOrSubsets obj = new CountMaxOrSubsets();
        System.out.println(obj.countMaxOrSubsets(new int[]{3, 1}));             // 2
        System.out.println(obj.countMaxOrSubsets(new int[]{2, 2, 2}));          // 7
        System.out.println(obj.countMaxOrSubsets(new int[]{3, 2, 1, 5}));       // 6
    }
}