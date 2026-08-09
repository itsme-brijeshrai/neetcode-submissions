class Solution {
    public int[] getConcatenation(int[] nums) {
        int index = 0;
        int iterration = 0;
        int n = nums.length;
        int[] ans = new int[n * 2];
        
        for(int i = 0; i < n*2; i++){
            if(index >= n){
                ans[index] = nums[iterration];
                iterration++;
            }else{
                ans[i] = nums[i];
            }            
            index++;
        }

        return ans;
    }
}