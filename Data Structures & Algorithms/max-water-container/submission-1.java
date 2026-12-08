class Solution {
    public int maxArea(int[] heights) {
        int maxarea=Integer.MIN_VALUE;
        int s=0,e=heights.length-1;
        while(s<e){
            int width=e-s;
            int area=Math.min(heights[s],heights[e])*width;
            maxarea=Math.max(area,maxarea);
            if(heights[s]<heights[e]) s++;
            else e--;

        }
        return maxarea;
    }
}
