class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        if(n==0 || n==1) return n;
        int target =0;
        Map<Character, Integer> map = new HashMap<>();
        int l=0, r=0, maxf=0;
        while(r<n){
            map.put(s.charAt(r), map.getOrDefault(s.charAt(r), 0)+1);
            maxf = Math.max(maxf, map.get(s.charAt(r)));
            if(r-l+1 - maxf <= k){
                target = Math.max(target, r-l+1);
            }
            else {
                map.put(s.charAt(l), map.get(s.charAt(l))-1);
                l++;
            }
            r++;
        }
        
        return target;
    }
}