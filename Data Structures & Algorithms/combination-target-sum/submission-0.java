class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        dfsHelper(0, nums, target, res, new ArrayList<>()); 
        return res;
    }

    private void dfsHelper(int idx, int[] nums, int target, List<List<Integer>> combinationList,
        List<Integer> combination) {
        if (idx >= nums.length || target < 0) {
            return;
        }
        if (target == 0) {
            combinationList.add(new ArrayList<>(combination));
            return;
        }

        combination.add(nums[idx]);
        dfsHelper(idx, nums, target - nums[idx], combinationList, combination);

        combination.removeLast();
        dfsHelper(idx + 1, nums, target, combinationList, combination);
    }
}
