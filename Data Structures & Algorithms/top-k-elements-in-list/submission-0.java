class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int n : nums){map.merge(n, 1, Integer::sum);}
        int[] finalResult = new int[k];
        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());
        list.sort((a,b) -> b.getValue() - a.getValue());
        for(int i = 0; i < k; i++){finalResult[i] = list.get(i).getKey();}
        return finalResult;
    }
}
