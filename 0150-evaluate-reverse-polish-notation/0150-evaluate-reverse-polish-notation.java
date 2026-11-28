class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> st = new ArrayDeque<>();

        for (String s : tokens) {
            switch (s) {
                case "+":
                    st.push(st.pop() + st.pop());
                    break;

                case "-":
                    int b = st.pop();
                    int a = st.pop();
                    st.push(a - b);
                    break;

                case "*":
                    st.push(st.pop() * st.pop());
                    break;

                case "/":
                    int divisor = st.pop();
                    int dividend = st.pop();
                    st.push(dividend / divisor);
                    break;

                default:
                    st.push(Integer.parseInt(s));
            }
        }

        return st.pop();
    }
}