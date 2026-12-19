class Solution {
    public boolean isValid(String str) {
        int n = str.length();
        char openNormal = '(';
        char closeNormal = ')';
        char openSquare = '[';
        char closeSquare = ']';
        char openCurley = '{';
        char closeCurley = '}';

        Stack<Character> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            if (str.charAt(i) == openCurley || str.charAt(i) == openNormal || str.charAt(i) == openSquare) {
                st.push(str.charAt(i));
                continue;
            }
            if (st.isEmpty()) {
                return false;
            }
            if (str.charAt(i) == closeCurley && st.peek() == openCurley) {
                st.pop();
            } else if (str.charAt(i) == closeNormal && st.peek() == openNormal) {
                st.pop();
            } else if (str.charAt(i) == closeSquare && st.peek() == openSquare) {
                st.pop();
            } else {
                return false;
            }
        }
        if (!st.isEmpty()) {
            return false;
        } else {
            return true;
        }
    }
}