class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;
        Map<Character, Integer> map = new HashMap<>();
        Map<Character, Integer> map2 = new HashMap<>();
        int n1= s1.length(), n2 = s2.length(), i=0, l=0;
        while(i<n1){
            map.put(s1.charAt(i), map.getOrDefault(s1.charAt(i), 0) +1);
            i++;
        }
        for(int r=0; r<n2; r++){
            map2.put(s2.charAt(r), map2.getOrDefault(s2.charAt(r), 0) +1);
            if(r-l+1 > n1){
                map2.put(s2.charAt(l), map2.get(s2.charAt(l))-1);
                if(map2.get(s2.charAt(l)) == 0) map2.remove(s2.charAt(l));
                l++;
            }
            if(r-l+1 == n1 && map.equals(map2)) return true;
        }
        return false;
    }
}
