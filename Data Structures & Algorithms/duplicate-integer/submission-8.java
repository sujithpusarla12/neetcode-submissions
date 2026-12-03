class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Integer> table = new HashMap<>();
        for(int i: nums){
            table.put(i, table.getOrDefault(i, 0)+1);
            if(table.get(i)>1) return true;
        }
        return false;
    }
}