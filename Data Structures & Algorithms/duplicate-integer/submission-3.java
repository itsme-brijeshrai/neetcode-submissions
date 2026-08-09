class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Integer> numCountMap = new HashMap<>();
        for(int num : nums){
            int count = numCountMap.merge(num, 1, Integer::sum);
            if(count > 1){
                return true;
            }
        }
        return false;
    }
}