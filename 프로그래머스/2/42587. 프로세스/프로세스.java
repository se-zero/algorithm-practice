import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int solution(int[] priorities, int location) {
        Queue<int[]> queue = new LinkedList<>();

        for (int i = 0; i < priorities.length; i++) {
            queue.offer(new int[]{i,priorities[i]});
        }

        Arrays.sort(priorities);

        int nowWeight = priorities.length-1;
        int order = 0;
        
        while(!queue.isEmpty()) {
            int[] cur = queue.poll();
            if(cur[1] == priorities[nowWeight]){
                order++;
                nowWeight--;
                if(cur[0]==location){
                    return order;
                }
            } else {
                queue.offer(cur);
            }
        }
        return -1;
    }
}