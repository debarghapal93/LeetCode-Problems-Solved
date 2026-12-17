class Solution {
    public int finalPositionOfSnake(int n, List<String> commands) {
         int i=0;
        int j=0;
        for(int k=0;k<commands.size();k++){
            String s=commands.get(k);
            if(s.equals("UP")){
                i--;
            }
            else if(s.equals("DOWN")){
                i++;
            }
            else if(s.equals("RIGHT")){
                j++;
            }
            else{
                j--;
            }
        }
        return ((i*n)+j);
    }
}