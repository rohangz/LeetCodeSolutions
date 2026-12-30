package problems;

public class Problem74Search2DMatrix {

    private int getRow(int mid, int totalCols) {
        return mid/totalCols;
    }
    private int getCol(int mid, int totalCols) {
        return mid%totalCols;
    }
    public boolean searchMatrix(int[][] matrix, int target) {
        int low=0,high=(matrix.length*matrix[0].length)-1;
        while(low<=high) {
            int mid=low + ((high-low)/2);
            int r=getRow(mid, matrix[0].length);
            int c=getCol(mid, matrix[0].length);
            if (matrix[r][c]==target) {
                return true;
            } else if (matrix[r][c]<target) {
                low=mid+1;
            } else {
                high=mid-1;
            }
        }
        return false;
    }
}
