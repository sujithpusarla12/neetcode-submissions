class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(int i=0; i<strs.length; i++){
            char[] chAr = strs[i].toCharArray();
            Arrays.sort(chAr);
            String key = new String(chAr);
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(strs[i]);
        }

        List<List<String>> answs = new ArrayList<>();
        for(List<String> s : map.values()){
            answs.add(s);
        }
        return answs;
    }
}
