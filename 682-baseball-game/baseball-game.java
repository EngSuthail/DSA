class Solution {
    public int calPoints(String[] operations) {
        List<Integer> nums = new ArrayList<>();
        for(int i = 0; i < operations.length; i++){
            if(operations[i].equals("+")){
                int sum = nums.get(nums.size() - 1) + nums.get(nums.size() - 2);
                nums.add(sum);
            } else if(operations[i].equals("D")){
                int double_d = nums.get(nums.size() - 1)*2;
                nums.add(double_d);
            } else if(operations[i].equals("C")){
                nums.remove(nums.size() - 1);
            } else {
                int x = Integer.parseInt(operations[i]);
                nums.add(x);
            }
        }
        int sum = 0;
        for (int n : nums) {
            sum += n;
        }
        return sum;
    }
}