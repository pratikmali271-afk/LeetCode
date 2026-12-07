class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int maxArea = 0;

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i <= n; i++) {

            // Virtual bar of height 0 at the end
            int currHeight = (i == n) ? 0 : heights[i];

            while (!st.isEmpty() &&
                   heights[st.peek()] >= currHeight) {

                int height = heights[st.pop()];

                int width;

                if (st.isEmpty()) {
                    width = i;
                } else {
                    width = i - st.peek() - 1;
                }

                int area = height * width;
                maxArea = Math.max(maxArea, area);
            }

            if (i < n) {
                st.push(i);
            }
        }

        return maxArea;
    }
    public int maximalRectangle(char[][] matrix) {
        int m = matrix[0].length;

        int[] height = new int[m];

        int maxAr = 0;
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[0].length; j++){
                if(matrix[i][j] == '1'){
                    height[j]++;
                } else{
                    height[j] = 0;
                }
            }
            int area = largestRectangleArea(height);
            maxAr = Math.max(area, maxAr);
        }
        return maxAr;
    }
}