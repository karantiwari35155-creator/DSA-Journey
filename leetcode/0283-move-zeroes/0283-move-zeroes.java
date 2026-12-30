class Solution {
    public void moveZeroes(int[] nums) {
        int insertPos = 0;
        int n = nums.length;

        // 1. Shift all non-zero elements to the front (1 write per element)
        for (int i = 0; i < n; i++) {
            if (nums[i] != 0) {
                nums[insertPos++] = nums[i];
            }
        }

        // 2. Fill the rest of the array with 0s
        while (insertPos < n) {
            nums[insertPos++] = 0;
        }
    }
}
