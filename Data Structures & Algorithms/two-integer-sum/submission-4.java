class Solution {
    public int[] twoSum(int[] nums, int target) {
        var pairs = new HashMap<Integer, Integer>();

        for (var i = 0; i < nums.length; i++) {
            var pair = target - nums[i];
            if (pairs.containsKey(pair)) {
                return new int[] { pairs.get(pair), i };
            }

            pairs.put(nums[i], i);
        }

        return new int[] {};
    }
}
