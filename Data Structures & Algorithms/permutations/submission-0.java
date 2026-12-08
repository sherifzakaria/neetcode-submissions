class Solution {
    public List<List<Integer>> permute(int[] nums) {
        if (nums.length == 0) {
            return Arrays.asList(new ArrayList<>());
        }
        List<List<Integer>> res = new ArrayList<>();
        var prems = permute(Arrays.copyOfRange(nums, 1, nums.length));
        for (List<Integer> p : prems) {
            for (int pos = 0; pos < p.size() + 1; pos++) {
                List<Integer> pCopy = new ArrayList<>(p);
                pCopy.add(pos, nums[0]);
                res.add(pCopy);
            }
        }
        return res;
    }
}
