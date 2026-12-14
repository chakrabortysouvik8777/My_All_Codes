class Solution {
    public int equalPairs(int[][] grid) {
        int n = grid.length;
        int count = 0;
        Map<String, Integer> rowFrequencies = new HashMap<>();
        
        // Serialize each row into a String and store its frequency
        for (int[] row : grid) {
            String rowStr = Arrays.toString(row);
            rowFrequencies.put(rowStr, rowFrequencies.getOrDefault(rowStr, 0) + 1);
        }
        
        // Build each column and check if it exists in the row map
        for (int c = 0; c < n; c++) {
            int[] col = new int[n];
            for (int r = 0; r < n; r++) {
                col[r] = grid[r][c];
            }
            String colStr = Arrays.toString(col);
            count += rowFrequencies.getOrDefault(colStr, 0);
        }
        
        return count;
    }
}
