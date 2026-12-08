class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> perms = new ArrayList<>();
        perms.add(new ArrayList<>());
        for (int i = 0; i < nums.length; i++) {
            List<List<Integer>> currPerms = new ArrayList<>();
            for (List<Integer> p : perms) {
                for (int pos = 0; pos < p.size() + 1; pos++) {
                    List<Integer> copyP = new ArrayList<>(p);
                    copyP.add(pos, nums[i]);
                    currPerms.add(copyP);
                }
            }
            perms = currPerms;
        }

        return perms;
    }
}
