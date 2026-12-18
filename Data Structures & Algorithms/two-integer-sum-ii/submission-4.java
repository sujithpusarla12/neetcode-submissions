class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        int i=1, j=n;
        while(i<j){
            int match = nums[i-1] + nums[j-1];
            if(target < match){
                j--;
            }
            else if(target > match){
                i++;
            }
            else
            return new int[]{i,j};
        }
        return new int[]{0};
    }
}
