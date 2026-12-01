class Solution {
    public int minimumRecolors(String blocks, int k) {
        int whites = 0;
        int min = Integer.MAX_VALUE;
        for(int right = 0; right < blocks.length(); right++){
            if(blocks.charAt(right) == 'W') {
                whites++;
            } 
            if(right >= k - 1){
                if(min > whites) min = whites;
                if(blocks.charAt(right - k + 1) == 'W') whites--;
            }
        }
        return min;
    }
}