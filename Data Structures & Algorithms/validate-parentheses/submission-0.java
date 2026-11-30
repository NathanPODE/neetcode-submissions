class Solution {
    public boolean isValid(String s) {
        Stack<Character> result = new Stack<>();
        Map<Character, Character> map = new HashMap<>();

        map.put(')', '(');
        map.put(']', '[');
        map.put('}', '{');

        for(char c : s.toCharArray()){
            if(map.containsKey(c)){
                if(!result.isEmpty() && result.peek() == map.get(c)){
                result.pop();
                } else {
                return false;
                }
            } else {
                result.push(c);
            }
        }
    return result.isEmpty();
    }
}
