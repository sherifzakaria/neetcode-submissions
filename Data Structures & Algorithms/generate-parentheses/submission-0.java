class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        backtrack(n, n, res, new StringBuilder());
        return res;
    }

    private void backtrack(int l, int r, List<String> res, StringBuilder curr) {
        if (l == 0 && r == 0) {
            res.add(curr.toString());
            return;
        }

        if (l > 0) {
            curr.append("(");
            l--;
            backtrack(l, r, res, curr);
            l++;
            curr.deleteCharAt(curr.length() - 1);
        }

        if (l < r && r > 0) {
            curr.append(")");
            r--;
            backtrack(l, r, res, curr);
            r++;
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}
