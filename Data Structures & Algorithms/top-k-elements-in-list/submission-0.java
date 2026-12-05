
class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        int n = nums.length;
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int m = set.size();

        List<Integer> unique = new ArrayList<>(set);
        int[][] a = new int[m][2];

        for (int i = 0; i < m; i++) {
            a[i][0] = unique.get(i);
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (a[i][0] == nums[j]) {
                    a[i][1]++;
                }
            }
        }
        Arrays.sort(a, (x, y) -> Integer.compare(y[1], x[1]));

        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = a[i][0];
        }

        return res;
    }
}
