class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int[] pre = new int[n];
        int[] suf = new int[n];
        pre[0] = 0;
        suf[n-1] = 0;
        int cur = height[0], cur1 = height[n-1], total = 0;
        for(int i=1; i<n; i++){
            pre[i] = cur;
            cur = Math.max(cur, height[i]);
        }
        for(int i=n-2; i>=0; i--){
            suf[i] = cur1;
            cur1 = Math.max(cur1, height[i]);
        }
        for(int i=0; i<n; i++){
            total = total + Math.max(0, Math.min(pre[i], suf[i]) - height[i]);
        }
        return total;
    }
}