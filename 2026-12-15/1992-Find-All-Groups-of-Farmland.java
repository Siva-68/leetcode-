import java.util.ArrayList;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int rows = land.length;
        int cols = land[0].length;

        ArrayList<int[]> farm = new ArrayList<>();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (land[i][j] == 1) {
                    int[] bounds = {i, j, i, j};
                    findIndex(land, i, j, bounds);
                    farm.add(bounds);
                }
            }
        }

        return farm.toArray(new int[farm.size()][]);
    }

    private void findIndex(int[][] land, int row, int col, int[] bounds) {
        if (row >= land.length || col >= land[0].length || land[row][col] == 0) {
            return;
        }

        // Mark this cell as visited.
        land[row][col] = 0;

        // Update the bottom-right corner of the farmland group.
        bounds[2] = Math.max(bounds[2], row);
        bounds[3] = Math.max(bounds[3], col);

        // Explore the adjacent cells downwards and to the right.
        findIndex(land, row + 1, col, bounds);
        findIndex(land, row, col + 1, bounds);
    }
}
