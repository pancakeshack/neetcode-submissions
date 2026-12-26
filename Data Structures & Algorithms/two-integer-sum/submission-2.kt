class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val seen = mutableMapOf<Int, Int>()

        for ((i, num) in nums.withIndex()) {
            val pair = target - num
            if (pair in seen) {
                return intArrayOf(seen[pair]!!, i)
            }
            seen[num] = i
        }

        return intArrayOf()
    }
}
