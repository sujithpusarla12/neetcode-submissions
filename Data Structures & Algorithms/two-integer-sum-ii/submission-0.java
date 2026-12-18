class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        int i=1, j=n;
        while(i<=j){
            if(target < nums[i-1] + nums[j-1]){
                j--;
            }
            else if(target > nums[i-1] + nums[j-1]){
                i++;
            }
            else
            return new int[]{i,j};
        }
        return new int[]{0};
    }
}
