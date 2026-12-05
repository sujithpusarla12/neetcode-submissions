class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(int i=0; i<strs.length; i++){
            char[] chAr = strs[i].toCharArray();
            Arrays.sort(chAr);
            String key = new String(chAr);
            map.computeIfAbsent(key, 
            k -> new ArrayList<>()).add(strs[i]);
            //map.get(key).add(strs[i]);
        }
        return new ArrayList(map.values());
    }
}
