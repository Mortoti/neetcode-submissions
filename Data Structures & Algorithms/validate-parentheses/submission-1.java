class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack <>();
         char top;
        for (char c : s.toCharArray()){
            if (c == '(' || c == '{' || c == '['){
                stack.push(c);
            }
            else{
                if (stack.isEmpty()){
                    return false;
                }
                else {
                     top = stack.pop();
                }
                if(c == ')' && top != '(') return false;
                if (c == '}' && top != '{') return false;
                if ( c == ']' && top != '[')  return false;
            }

        }
        return stack.isEmpty();
        
    }
}
