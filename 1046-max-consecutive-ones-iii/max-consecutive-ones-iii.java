class Solution {
    public int longestOnes(int[] nums, int k) {
        int zeros = 0, left = 0, max = 0, windowSize = 0;
        for(int right = 0; right < nums.length; right++){
            if(nums[right] == 0) zeros++;
            while(zeros > k) {
                if(nums[left] == 0) zeros--;
                left++;
            }
            windowSize = right - left + 1;
            if(max < windowSize) max = windowSize;
        }
        return max;
    }
}