class Solution {
    public String minWindow(String s, String t) {
        if(s.length() < t.length()) return "";
        int sl = s.length(), tl = t.length();
        Map<Character, Integer> map1 = new HashMap<>();
        Map<Character, Integer> map2 = new HashMap<>();
        int min_len = Integer.MAX_VALUE;
        String target = "";
        for(int i=0; i<tl; i++){
            map1.put(t.charAt(i), map1.getOrDefault(t.charAt(i), 0) +1);
        }
        int l=0, r=0;
        while(r<sl){
            if(map1.containsKey(s.charAt(r))){
                map2.put(s.charAt(r), map2.getOrDefault(s.charAt(r), 0) +1);
                while(letsCompare(map1, map2)){
                    if(min_len > r-l+1){
                        target = s.substring(l,r+1);
                        min_len = r-l+1;
                    }
                    if(map1.containsKey(s.charAt(l))){
                        map2.put(s.charAt(l), map2.get(s.charAt(l)) -1);
                    }
                    l++;
                }
            }
            r++;
        }
        return target;
    }

    private boolean letsCompare(Map<Character, Integer> map1,
                            Map<Character, Integer> map2) {
    for (char ch : map1.keySet()) {
        if (map2.getOrDefault(ch, 0) < map1.get(ch)) {
            return false;
        }
    }
    return true;
    }
}
