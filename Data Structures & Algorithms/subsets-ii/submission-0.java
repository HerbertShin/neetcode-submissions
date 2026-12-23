class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(nums, 0, new HashSet<>(), new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int index, Set<String> exists, List<Integer> subresult, List<List<Integer>> result) {
        if (index == nums.length) {
            String key = subresult.toString();
            
            if (exists.add(key)) {
                result.add(new ArrayList<>(subresult));
            }

            return;
        }

        subresult.add(nums[index]);
        backtrack(nums, index + 1, exists, subresult, result);

        subresult.remove(subresult.size() - 1);
        backtrack(nums, index + 1, exists, subresult, result);
    }
}
