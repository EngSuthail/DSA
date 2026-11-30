class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0, max = 0, longest_str = 0;
        HashSet<Character> set = new HashSet<>();
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            while(set.contains(c)){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(c);
            max = right - left + 1;
            if(longest_str < max){
                longest_str = max;
            }
        }
        return longest_str;
    }
}
