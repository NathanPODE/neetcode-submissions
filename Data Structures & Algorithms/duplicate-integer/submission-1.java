class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        int i = 0;

        while(i < nums.length){
            if(map.containsValue(nums[i])){
                return true;
            } else {
                map.put(i, nums[i]);
                i++;
            }
        }
        return false;
    }
}