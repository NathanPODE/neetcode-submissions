class Solution {
    public int[] productExceptSelf(int[] nums) {
        int totalProduct = 1;
        boolean containsZero = false;

        for(int num : nums){
            if(num == 0 && containsZero == true){
                return new int[nums.length];
            } else if(num ==0){
                containsZero = true;
                continue;
            } else {
                totalProduct *= num;
            }
        }

        int[] products = new int[nums.length];

        if(containsZero){
            for(int i = 0; i < nums.length; i++){
                if(nums[i] == 0){
                    products[i] = totalProduct;
                }
            }
        } else {
            for(int i = 0; i < nums.length; i++){
                if(nums[i] == 0){
                    products[i] = totalProduct;
                }
                
                products[i] = totalProduct / nums[i];
            }
        }
        return products;
    }
}  
