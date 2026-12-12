class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> palindroms = new ArrayList<>();
        backtrack(0, s, palindroms, new ArrayList<>());
        return palindroms;
    }

    private void backtrack(int idx, String s, List<List<String>> palindroms, List<String> curr) {
        if (idx == s.length()) {
            palindroms.add(new ArrayList<>(curr));
            return;
        }

        for (int end = idx; end < s.length(); end++) {
            String split = s.substring(idx, end + 1);
            if (!isPalindrom(split)) {
                continue;
            }

            curr.add(split);
            backtrack(end + 1, s, palindroms, curr);
            curr.removeLast();
        }
    }

    private boolean isPalindrom(String s) {
        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(s.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }
}