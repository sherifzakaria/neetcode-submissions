class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> perms = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        backtrack(nums, used, perms, new ArrayList<>());
        return perms;
    }

    private void backtrack(
        int[] nums, boolean[] used, List<List<Integer>> perms, List<Integer> curr) {
        if (curr.size() == nums.length) {
            perms.add(new ArrayList<>(curr));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }
            curr.add(nums[i]);
            used[i] = true;
            backtrack(nums, used, perms, curr);
            curr.removeLast();
            used[i] = false;
        }
    }
}