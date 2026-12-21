class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        Arrays.sort(nums);
        List<Integer> result = new ArrayList<>();
        int n = nums.length;

        // 1. before the first value
        for (int v = 1; v < nums[0]; v++) result.add(v);

        // 2. gaps between neighbours (your idea, simplified)
        for (int i = 0; i < n - 1; i++) {
            for (int v = nums[i] + 1; v < nums[i + 1]; v++) result.add(v);
        }

        // 3. after the last value
        for (int v = nums[n - 1] + 1; v <= n; v++) result.add(v);

        return result;
    }
}