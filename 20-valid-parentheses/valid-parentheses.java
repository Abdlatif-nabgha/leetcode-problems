class Solution {
    public boolean isValid(String s) {

        if (s.isEmpty() || s.length() % 2 == 1) return false;

        Deque<Character> stack = new ArrayDeque<>();

        for (Character ch : s.toCharArray()) {
            if (ch == '(') {
                stack.push(')');
            } else if (ch == '[') {
                stack.push(']');
            } else if (ch == '{') {
                stack.push('}');
            } else if (stack.isEmpty() || stack.pop() != ch) {
                return false;
            }
        }

        return stack.isEmpty();
    }
}