class Solution {
    public int maxProfit(int[] p) {
        int l=0,r=1,res = 0;
        while(r<p.length){
            if(p[l]<p[r]) res = Math.max(res, p[r]-p[l]);
            else l=r;    
            r++;
        }
        return res;
    }
}
