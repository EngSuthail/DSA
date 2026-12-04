class Solution {
    public int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int maxFreq = 0, max = 0, left = 0, windowSize = 0;
        for(int right = 0; right < s.length(); right++){
            count[s.charAt(right) - 'A']++;
            maxFreq = Math.max(maxFreq, count[s.charAt(right) - 'A']);
            while ((right - left + 1) - maxFreq > k) {
                count[s.charAt(left) - 'A']--;
                left++;
            }
            windowSize = right - left + 1;
            if(max < windowSize) max = windowSize;
        }
        return max;
    }
}