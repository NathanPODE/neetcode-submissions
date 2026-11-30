class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            int difference = target - nums[i];
            if(map.containsKey(difference)){
                int[] result = new int[2];
                result[0] = map.get(difference);
                result[1] = i;
                return result;
            } else {
                map.put(nums[i], i);
            }
        }
       return null;
    }
}
