class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        combinationSumHelper(0, target, candidates, result, new ArrayList<>());
        return result;
    }

    private void combinationSumHelper(
        int idx, int target, int[] candidates, List<List<Integer>> result, List<Integer> comb) {
        if (target == 0) {
            result.add(new ArrayList<>(comb));
            return;
        }
        if (idx >= candidates.length || candidates[idx] > target) {
            return;
        }

        comb.add(candidates[idx]);
        combinationSumHelper(idx + 1, target - candidates[idx], candidates, result, comb);

        comb.removeLast();
        while (idx < candidates.length - 1 && candidates[idx] == candidates[idx + 1]) {
            idx++;
        }
        combinationSumHelper(idx + 1, target, candidates, result, comb);
    }
}