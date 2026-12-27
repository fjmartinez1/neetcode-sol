class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int low = 0;
        int high = matrix.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            int rowLength = matrix[mid].length;

            if (target >= matrix[mid][0] && target <= matrix[mid][rowLength - 1]) {
                int currLow = 0;
                int currHigh = rowLength - 1;

                while (currLow <= currHigh) {
                    int currMid = currLow + (currHigh - currLow) / 2;

                    if (matrix[mid][currMid] == target) {
                        return true;
                    } else if (matrix[mid][currMid] < target) {
                        currLow = currMid + 1;
                    } else {
                        currHigh = currMid - 1;
                    }
                }

                return false;
            } else if (target < matrix[mid][0]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return false;
    }
}
