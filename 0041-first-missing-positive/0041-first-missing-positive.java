class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        boolean[] mark = new boolean[n + 1]; // considering example 1 // 0 1 2 3 -> true, true, true, false
        for (int num : nums) {
            if (num > 0 && num <= n)
                mark[num] = true;
        }

        for (int i = 1; i < n + 1; i++) {
            if (mark[i] != true) 
                return i;
        }

        return n + 1;
    }
}