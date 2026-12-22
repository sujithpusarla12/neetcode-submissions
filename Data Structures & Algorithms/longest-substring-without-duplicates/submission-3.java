class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=0, r=1;
        int n = s.length();
        if(n==0) return 0;
        Set<Character> set = new HashSet<>();
        set.add(s.charAt(0));
        int target=1;
        while(l<r && r<n){
            while(set.contains(s.charAt(r))){
                set.remove(s.charAt(l));
                l++;
            }
            set.add(s.charAt(r));
            target = Math.max(target, set.size());
            r++;
        }
        return target;
    }
}
