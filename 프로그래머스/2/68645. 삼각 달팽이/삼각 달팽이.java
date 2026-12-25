class Solution {
    public int[] solution(int n) {
        int[][] box = new int[n][n];

        int x = -1;
        int y = 0;
        int num = 1;

        for(int i = 0; i < n; i++){
            for(int j = i; j < n; j++){
                if(i%3 == 0) {
                    x++;
                } else if(i%3 == 1) {
                    y++;
                } else {
                    x--;
                    y--;
                }
                
                box[x][y] = num++;
            }
        }
        
        int[] answer = new int[n*(n+1) / 2];
        int index = 0;
        
        for(int i=0; i<n; i++){
            for(int j=0; j<i+1; j++){
                answer[index] = box[i][j];
                index++;
            }
        }
        return answer;
    }
}