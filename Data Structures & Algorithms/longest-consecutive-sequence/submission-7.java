class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int n:nums){
            set.add(n);
        }
        int best = 0;
        for(int x:set){
            if(!set.contains(x-1)){
                int current = x;
                int length = 1;
                while(set.contains(current+1)){
                    current++;
                    length++;
                }
                if(length > best){
                    best = length;
                }
            }
            
        }
        return best;
    }
}
