class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> res = new ArrayList<>();
        for(int i=0; i<n-2; i++){
            if(i>0 && nums[i] == nums[i-1])
            continue;
            int j=i+1, k=n-1;
            while(j<k){
                int target = nums[j]+nums[k];
                int source = nums[i]*(-1);
                if(target == source){
                    res.add(Arrays.asList(nums[j], nums[i], nums[k]));
                    j++;
                    k--;
                    while(j<k && nums[j] == nums[j-1]) j++;
                    while(j<k && nums[k] == nums[k+1]) k--;
                }
                else if(target < source) j++;
                else if(target > source) k--;
            }
        }
        return res;
    }
}
