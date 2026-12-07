class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0, zeroCount = 0, maxLength = 0;

        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) zeroCount++;
            if (zeroCount > k && nums[left++] == 0) zeroCount--;
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
