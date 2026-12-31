class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        int x = image[sr][sc];

        if(x == color) return image;

        f(image, sr, sc, color, x);

        return image;
    }

    void f(int[][] image, int row, int col, int color, int x) {

        if(row < 0 || col < 0 ||
           row >= image.length || col >= image[0].length ||
           image[row][col] != x) {
            return;
        }

        image[row][col] = color;

        // Up
        f(image, row-1, col, color, x);

        // Down
        f(image, row+1, col, color, x);

        // Right
        f(image, row, col+1, color, x);

        // Left
        f(image, row, col-1, color, x);
    }
}