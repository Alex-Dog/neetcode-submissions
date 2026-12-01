class Solution {
    public int maxArea(int[] heights) {
        int biggestSoFar = -1;
        int begin = 0;
        int end = heights.length - 1;
        while (begin < end) {
            int area = (end - begin) * Math.min(heights[begin], heights[end]);
            if (area > biggestSoFar) {
                biggestSoFar = area;
            }
            if (heights[begin] < heights[end]) {
                begin++;
            } else {
                end--;
            }
        }
        return biggestSoFar;
    }
}
