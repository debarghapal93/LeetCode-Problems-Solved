class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int[] arr = new int[2];
        int count1 = 0, count2 = 0;
        for (int i = 0; i < mat.length; i++){
            for (int j = 0; j < mat[0].length; j++){
                if (mat[i][j] == 1) count1++;
                if (count1 > count2){
                    count2 = count1;
                    arr[0] = i;
                }
            }
            arr[1] = count2;
            count1 = 0;
        }
        return arr;
    }
}