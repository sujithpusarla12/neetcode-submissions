class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<Integer>> map = new HashMap<>();
        for(int i=0; i<strs.length; i++){
            char[] chAr = strs[i].toCharArray();
            Arrays.sort(chAr);
            String key = new String(chAr);
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(i);
        }

        List<List<String>> answs = new ArrayList<>();
        for(String s : map.keySet()){
            List<String> ans = new ArrayList<>();
            for(Integer ind : map.get(s)){
                ans.add(strs[ind]);
            }
            answs.add(ans);
        }
        return answs;
    }
}
