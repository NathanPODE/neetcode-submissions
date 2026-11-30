class Solution {
    public boolean isPalindrome(String s) {
        String newStr = s.trim().toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
        
        int left = 0, right = newStr.length() - 1;

        while(left <= right){
            if(newStr.charAt(left) != newStr.charAt(right)){
                return false;
            } else {
                left++;
                right--;
            }
        }

        return true;
        
    }
}
