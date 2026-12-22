class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char word = s.charAt(i);

            if (word == '(' || word == '{' || word == '[') {
                stack.push(word);
            }
            else if (stack.isEmpty()) {
                return false;
            }
            else if (word == ')' && stack.peek() == '(') {
                stack.pop();
            }
            else if (word == '}' && stack.peek() == '{') {
                stack.pop();
            }
            else if (word == ']' && stack.peek() == '[') {
                stack.pop();
            }
            else {
                return false;
            }
        }

        return stack.isEmpty();
    }
}