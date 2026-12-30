// Last updated: 30/12/2026, 20:29:54
1class Solution {
2    public int maximalRectangle(char[][] matrix) {
3        if (matrix == null || matrix.length == 0 || matrix[0].length == 0)
4            return 0;
5        int rows = matrix.length;
6        int cols = matrix[0].length;
7        int[] heights = new int[cols + 1]; 
8        int maxArea = 0;
9        for (char[] row : matrix) {
10            for (int i = 0; i < cols; i++) {
11                heights[i] = (row[i] == '1') ? heights[i] + 1 : 0;
12            }
13            int n = heights.length; 
14            for (int i = 0; i < n; i++) {
15                for (int j = i, minHeight = Integer.MAX_VALUE; j < n; j++) {
16                    minHeight = Math.min(minHeight, heights[j]);
17                    int area = minHeight * (j - i + 1);
18                    maxArea = Math.max(maxArea, area);
19                }
20            }
21        }
22        return maxArea;
23    }
24}