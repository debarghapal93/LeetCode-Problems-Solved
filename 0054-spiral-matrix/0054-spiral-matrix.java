class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> ans = new ArrayList<>();
        int m = matrix.length, n = matrix[0].length;
        int firstRow = 0, firstCol = 0, lastRow = m - 1, lastCol = n - 1;
        int totalNumEle = m * n;
        while (ans.size() < totalNumEle){
            for (int i = firstRow; i <= lastCol; i++){
                ans.add(matrix[firstRow][i]);
            }
            firstRow++;
            if (ans.size() == totalNumEle) break;
            for (int j = firstRow; j <= lastRow; j++){
                ans.add(matrix[j][lastCol]);
            }
            lastCol--;
            if (ans.size() == totalNumEle) break;
            for (int i = lastCol; i >= firstCol; i--){
                ans.add(matrix[lastRow][i]);
            }
            lastRow--;
            if (ans.size() == totalNumEle) break;
            for (int j = lastRow; j >= firstRow; j--){
                ans.add(matrix[j][firstCol]);
            }
            firstCol++;
        } 
        return ans;
    }
}