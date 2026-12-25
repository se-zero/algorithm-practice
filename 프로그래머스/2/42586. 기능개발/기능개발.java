import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        int n = progresses.length;
        int[] tmp = new int[n];
        int count = 0; // 배포 횟수

        int day = 0;
        int idx = 0; // 배포 맨 앞 기능 인덱스

        while(idx < n){
            day++;

            if(progresses[idx]+speeds[idx]*day >= 100){
                int deployed = 0;

                while(idx<n && progresses[idx]+speeds[idx]*day >= 100){
                    deployed++;
                    idx++;
                }

                tmp[count++] = deployed;
            }
        }
        return Arrays.copyOf(tmp,count);
    }
}