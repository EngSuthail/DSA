class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double average = 0, max_avg = Double.NEGATIVE_INFINITY; 
        int sum = 0;
        for(int right = 0; right < nums.length; right++){
            sum += nums[right];
            if(right >= k - 1){
                average = (double)sum/k;
                if(max_avg < average) max_avg = average;
                sum -= nums[right - k + 1];
            }
        }
        return max_avg; 
    }
}