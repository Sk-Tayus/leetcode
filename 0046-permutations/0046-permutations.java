class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    public void helper(int[] arr, List<Integer> list, boolean[] used) {
        // Base case: A permutation is complete when it contains all elements
        if (list.size() == arr.length) {
            ans.add(new ArrayList<>(list));
            return;
        }

        // Always start from index 0 because order matters in permutations
        for (int i = 0; i < arr.length; i++) {
            // Skip elements already used in the current path
            if (used[i]) continue;

            // Choose
            used[i] = true;
            list.add(arr[i]);

            // Explore
            helper(arr, list, used);

            // Un-choose (Backtrack)
            list.remove(list.size() - 1);
            used[i] = false;
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        List<Integer> list = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        helper(nums, list, used);
        return ans;
    }
}
