class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val seen = mutableMapOf<Int, Int>()

        for ((i, num) in nums.withIndex()) {
            val pair = target - num
            seen[pair]?.let { return intArrayOf(it, i) }
            seen[num] = i
        }

        return intArrayOf()
    }
}
