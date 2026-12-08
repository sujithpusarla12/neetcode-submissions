public class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        if(n==0) return 0;
        Set<Integer> set = new HashSet<>();
        for(int i=0; i<n; i++){
            set.add(nums[i]);
        }
        int total = 1;
        for(int i=0; i<n; i++){
            int a = nums[i];
            int count =1;
            if(!set.contains(a-1)){
                while(set.contains(a+1)){
                a++;
                count++;
                }
            }
            if(count> total){
                total = count;
            }
        }
        return total;
    }
}