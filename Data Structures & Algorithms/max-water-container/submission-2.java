class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int i=0, j=n-1;
        int res = 0;
        while(i<j){
            int l = j-i;
            int b = Integer.min(heights[i], heights[j]);
            int area = l*b;
            if(area > res){
                res = area;
            }
            if(heights[i]>heights[j]) j--;
            else i++;
        }
        return res;
    }
}
