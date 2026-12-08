class Solution {
    public int maxArea(int[] heights) {
        int s=0,e=heights.length-1;
        int maxarea=Integer.MIN_VALUE;
        while(s<=e){
            int width=e-s;
            int area=Math.min(heights[s],heights[e])*width;
            maxarea=Math.max(maxarea,area);
            if(heights[s]<heights[e]) s++;
            else e--;

        }
        return maxarea;
    }
}
