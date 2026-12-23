class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> w = new HashSet<>();
        int l=0;
        int best=0;

        for(int r=0;r<s.length();r++){
            while(w.contains(s.charAt(r))){
                w.remove(s.charAt(l));
                l++;
            }
            
            w.add(s.charAt(r));
            int length=r-l+1;
            if(length>best){
                best=length;
            }
        }
        return best;
    }
}