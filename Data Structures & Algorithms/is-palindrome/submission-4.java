class Solution {
    public boolean isPalindrome(String s) {
       int begin = 0, end = s.length() -1;

       while(begin < end){

        while(begin < end && !isAlphanum(s.charAt(begin))){
            begin++;
        }
        while(end > begin && !isAlphanum(s.charAt(end))){
            end--;
        }

        if(Character.toLowerCase(s.charAt(begin)) != Character.toLowerCase(s.charAt(end))){
            return false;
        }
        begin++; 
        end--;
       }
        return true;
    }

    public boolean isAlphanum(char c){
        return(c >= 'A' && c <= 'Z' || c >= 'a' && c <= 'z' || c >= '0' && c <='9');
    }
}
