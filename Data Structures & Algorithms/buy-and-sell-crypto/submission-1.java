class Solution {
    public int maxProfit(int[] p) {
        int l=0,r=1;
        int res = 0;
        int n = p.length;
        while(r<n && l<r){
            if(p[l]<p[r]){
                res = Math.max(res, p[r]-p[l]);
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
