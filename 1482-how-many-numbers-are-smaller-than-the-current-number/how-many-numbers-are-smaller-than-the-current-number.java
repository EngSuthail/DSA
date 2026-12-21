class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] results = new int[nums.length];
        for(int i = 0; i < nums.length; i++){
            for(int j = i + 1; j < nums.length; j++){
                if(nums[i] > nums[j]) results[i]++;
                else if (nums[i] < nums[j]) results[j]++;
            }
        }
        return results;
    }
}