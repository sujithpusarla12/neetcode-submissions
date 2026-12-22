class Solution {
    public int maxProfit(int[] p) {
        int l=0,r=1;
        int res = 0;
        int n = p.length;
        while(r<n && l<r){
            if(p[l]<p[r]){
                int cur = p[r] - p[l];
                if(cur>=res){
                    res = cur;
                }
                r++;
            }
            else{
                l=r;
                r++;
            }
        }
        return res;
    }
}
