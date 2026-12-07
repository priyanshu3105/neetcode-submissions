class NumMatrix {

    private int[][] padMat; // making a new matrix with padding
    public NumMatrix(int[][] matrix) {
        int rows = matrix.length;
        int col = matrix[0].length;
        padMat = new int[rows+1][col+1];

        for(int r = 0;r<rows;r++){
            int prefix=0;
            for(int c=0;c<col;c++){
                prefix += matrix[r][c]; // adding every cell of the matrix in the prefix
                //the sum above the particular element(element in the above row) [r+1-1][c+1]
                int above = padMat[r][c+1]; //here we are including the sum of the previous rows
                padMat[r+1][c+1] = prefix + above;
            }
        }

    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        row1++; col1++; row2++; col2++; //  2 2 3 3

        int bottomRight = padMat[row2][col2]; //45
        int above = padMat[row1 - 1][col2]; //6
        int left = padMat[row2][col1-1];//12
        int topLeft = padMat[row1-1][col1-1]; //1
        return bottomRight - above - left + topLeft;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */