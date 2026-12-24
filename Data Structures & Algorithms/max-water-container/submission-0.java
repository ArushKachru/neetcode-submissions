class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        int biggestArea = 0;
        while (left < right){
            int area = (right - left) * Math.min(heights[left], heights[right]);
            biggestArea = Math.max(area, biggestArea);
            if (heights[right] < heights[left]) {
                right--;
            } else {
                left++;
}
        }
        return biggestArea; 
    }
}
