
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            map.putIfAbsent(nums[i], 0);
            map.put(nums[i], map.get(nums[i])+1);
        }
        int m = map.size();
        int[][] a = new int[m][2];
        int j=0;
        for(Integer i : map.keySet()){
            a[j][0] = i;
            a[j][1] = map.get(i);
            j++;
        }

        Arrays.sort(a, (x,y) -> Integer.compare(y[1],x[1]));

        int[] res = new int[k];
        for(int i=0; i<k; i++){
            res[i] = a[i][0];
        }
        return res;
    }
}
