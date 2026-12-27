class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, new ArrayList<>(), result, new HashSet<>(), 0, new int[41]);
        return result;   
    }

    private void backtrack(int[] nums, List<Integer> subresult, List<List<Integer>> result, Set<String> subsets, int index, int[] freq) {
        if (index == nums.length) {
            String key = Arrays.toString(freq);

            if (!subsets.contains(key)) {
                subsets.add(key);
                result.add(new ArrayList<>(subresult));
            }
            
            return;
        }

        freq[nums[index] + 20] += 1;
        subresult.add(nums[index]);
        backtrack(nums, subresult, result, subsets, index + 1, freq);

        freq[nums[index] + 20] -= 1;
        subresult.remove(subresult.size() - 1);
        backtrack(nums, subresult, result, subsets, index + 1, freq);
    }
}
