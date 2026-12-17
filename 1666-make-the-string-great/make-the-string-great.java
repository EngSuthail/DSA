class Solution {
    public String makeGood(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for(int i = 0; i < s.length(); i++){
            if(!stack.isEmpty() && (Math.abs(s.charAt(i) - stack.peek()) == 32) ){
                stack.pop();
            } else {
                stack.push(s.charAt(i));
            }
        }

        StringBuilder sb = new StringBuilder();
        for(char c: stack){
           sb.append(c);
        }
        return sb.reverse().toString();
    }
}