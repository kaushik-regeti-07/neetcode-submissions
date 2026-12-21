class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int num : nums){
            if(map.containsKey(num)){
                map.put(num,map.get(num)+1);
            } else {
                map.put(num,1);
            }
        }
        List<Integer> unique = new ArrayList();
        for(int n:map.keySet()){
            unique.add(n);
        }

        unique.sort((a,b) -> Integer.compare(map.get(b),map.get(a)));

        int[] result = new int[k];
        for(int i=0;i<k;i++){
            result[i] = unique.get(i);
        }
        return result;
    }
}
