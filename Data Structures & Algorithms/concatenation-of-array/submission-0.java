class Solution {
    public int[] getConcatenation(int[] nums) {
        int index = 0;
        int n = nums.length;
        int[] ans = new int[n * 2];

        for(int i = 0; i < n; i++){
            ans[i] = nums[i];
            index++;
        }

        for(int i = 0; i < n; i++){
            ans[index] = nums[i];
            index++;
        }

        return ans;
    }
}