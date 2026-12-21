class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(0, candidates, target, res, new ArrayList<>());
        return res;
    }

    private void backtrack(
        int idx, int[] candidates, int target, List<List<Integer>> res, List<Integer> curr) {
        if (target == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }

        if (idx == candidates.length || target < 0) {
            return;
        }

        curr.add(candidates[idx]);
        backtrack(idx + 1, candidates, target - candidates[idx], res, curr);

        while (idx < candidates.length - 1 && candidates[idx] == candidates[idx + 1]) {
            idx++;
        }
        curr.removeLast();
        backtrack(idx + 1, candidates, target, res, curr);
    }
}
