class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrack(0, 0, n, new StringBuilder(), result);
        return result;
    }

    private void backtrack(int open, int closed, int n, StringBuilder sb, List<String> result) {
        if (open == closed && open == n) {
            result.add(sb.toString());
            return;
        }

        if (open < n) {
            sb.append("(");
            backtrack(open + 1, closed, n, sb, result);
            sb.deleteCharAt(sb.length() - 1);
        }

        if (closed < open) {
            sb.append(")");
            backtrack(open, closed + 1, n, sb, result);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
