class Solution {
    public int finalPositionOfSnake(int n, List<String> commands) {
        int row = 0, col = 0;
        for (String comm : commands){
            switch (comm){
                case "UP":
                    row--;
                break;
                case "DOWN":
                    row++;
                break;
                case "RIGHT":
                    col++;
                break;
                case "LEFT":
                    col--;
                break;
            }
        }
        return row * n + col;
    }
}