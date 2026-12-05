class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> index = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            index.put(target-nums[i], i);
        }
        
        for(int i=0; i<nums.length; i++){
            if(index.containsKey(nums[i]) && i != index.get(nums[i])){
                return new int[]{i, index.get(nums[i])};
            }
        }
        return new int[0];
    }
}
