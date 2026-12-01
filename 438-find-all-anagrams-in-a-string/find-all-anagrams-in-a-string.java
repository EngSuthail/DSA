class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int[] count_p = new int[26];
        int[] count_s = new int[26];
        int window_len = p.length();

        List<Integer> list = new ArrayList<>();

        for(char c: p.toCharArray()){
            count_p[c - 'a']++;                        
        }

        for(int right = 0; right < s.length(); right++){
            count_s[s.charAt(right) - 'a']++;

            if(right >= window_len - 1){
                if(Arrays.equals(count_p, count_s)) list.add(right - window_len + 1);
                count_s[s.charAt(right - window_len + 1) - 'a']--;
            }
        }
        return list;
    }
}