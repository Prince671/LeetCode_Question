class Solution {
    public String reverseParentheses(String s) {
        Deque<Character> st = new ArrayDeque<>();
        StringBuilder ans = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (ch == ')') {
                StringBuilder temp = new StringBuilder();

                while (!st.isEmpty() && st.peek() != '(') {
                    temp.append(st.pop());
                }

                st.pop(); // Remove opening parenthesis

                for (char c : temp.toString().toCharArray()) {
                    st.push(c);
                }
            } else {
                st.push(ch);
            }
        }

        while (!st.isEmpty()) {
            ans.append(st.pop());
        }

        return ans.reverse().toString();
    }
}