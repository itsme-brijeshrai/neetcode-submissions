class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Integer> counter = new HashMap<>();
        for(int n : nums){
            if(counter.containsKey(n)){
                counter.merge(n, 1, Integer::sum);
            }else{
                counter.put(n, 1);
            }
            if(counter.get(n) > 1)return true;
        }

        return false;
    }
}