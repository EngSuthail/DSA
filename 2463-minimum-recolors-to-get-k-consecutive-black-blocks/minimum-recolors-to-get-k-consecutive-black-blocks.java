class Solution {
    public int minimumRecolors(String blocks, int k) {
        int[] count = new int[1];
        int min = Integer.MAX_VALUE;
        for(int right = 0; right < blocks.length(); right++){
            if(blocks.charAt(right) == 'W') {
                count[0]++;
            } 
            if(right >= k - 1){
                if(min > count[0]) min = count[0];
                if(blocks.charAt(right - k + 1) == 'W') count[0]--;
            }
        }
        return min;
    }
}