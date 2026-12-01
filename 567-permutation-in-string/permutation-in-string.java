class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] count1 = new int[26];
        int[] count2 = new int[26];

        int window_size = s1.length();

        for(char c: s1.toCharArray() ){
            count1[c - 'a']++;
        }

        for(int right = 0; right < s2.length(); right++ ){
            char rightChar = s2.charAt(right);
            count2[rightChar - 'a']++;

            if(right >= window_size - 1){
                boolean isIdentical = Arrays.equals(count1, count2);
                if(isIdentical) return true;

                char leftChar = s2.charAt(right - window_size + 1);
                count2[leftChar - 'a']--;
            }
        } 
        return false;   
    }
}