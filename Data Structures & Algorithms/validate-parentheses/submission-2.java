class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> charMap = Map.of('(', ')', '[', ']', '{', '}');
        Stack<Character> stack = new Stack<>();
        for (Character c : s.toCharArray()) {
            if (charMap.containsKey(c)) {
                stack.push(c);
            }
            if (charMap.containsValue(c)) {
                if (stack.isEmpty() || !charMap.get(stack.peek()).equals(c)) {
                    return false;
                }
                stack.pop();
            }
        }
        return stack.isEmpty();

    }
}
