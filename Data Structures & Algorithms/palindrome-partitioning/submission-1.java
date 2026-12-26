class Solution {
    private boolean[] visited;
    public List<List<String>> partition(String s) {
        visited = new boolean[s.length()];
        List<List<String>> res = new ArrayList<>();
        palindromSubstring(0, s, res, new ArrayList<>());
        return res;
    }

    private void palindromSubstring(int idx, String s, List<List<String>> res, List<String> curr) {
        if (idx == s.length()) {
            res.add(new ArrayList<>(curr));
            return;
        }
        if (idx > s.length()) {
            return;
        }

        for (int i = idx; i < s.length(); i++) {
            if (visited[i]) {
                continue;
            }
            String sub = s.substring(idx, i + 1);
            if (isPalindrom(sub)) {
                visited[idx] = true;
                curr.add(sub);
                palindromSubstring(i + 1, s, res, curr);
                curr.removeLast();
            }
        }
        visited[idx] = false;
    }

    private boolean isPalindrom(String sub) {
        for (int i = 0; i < sub.length() / 2; i++) {
            if (sub.charAt(i) != sub.charAt(sub.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }
}
