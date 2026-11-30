class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] res = new int[2*nums.length];
        int n = 0;

        while(n < 2 * nums.length){
            if(n < nums.length){
                res[n] = nums[n];
                n++;
            } else {
                res[n] = res[n - nums.length];
                n++;
            }
        }
        return res;
    }
}