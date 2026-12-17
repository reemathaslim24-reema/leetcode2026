class Solution {
    public String removeDuplicateLetters(String s) {
        Stack<Character> stack = new Stack<>();
        HashSet<Character> set = new HashSet<>();

        int[] lastindex = new int[26];

        for (int i = 0; i < s.length(); i++) {
            lastindex[s.charAt(i) - 'a'] = i;
        }

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);

            if (set.contains(curr)) {
                continue;
            }

            while (!stack.isEmpty() && stack.peek() > curr &&
                   lastindex[stack.peek() - 'a'] > i) {

                char removed = stack.pop();
                set.remove(removed);
            }

            stack.push(curr);
            set.add(curr);
        }

        StringBuilder sb = new StringBuilder();

        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }

        sb.reverse();

        return sb.toString();
    }
}