import java.util.*;

class Solution {
    public int[] solution(int[] fees, String[] records) {
        Map<String, Integer> inMap = new HashMap<>(); // 주차중인 차량, 시간
        Map<String, Integer> totalMap = new HashMap<>(); // 출차 완료된 차량, 시간

        // 입출차 집계
        for (String rec : records){
            String[] details = rec.split(" ");

            String[] times = details[0].split(":");
            int time = Integer.parseInt(times[0]) * 60 + Integer.parseInt(times[1]);
            String number = details[1];

            if (!inMap.containsKey(number)) {
                inMap.put(number,time);
            } else {
                int diff = time - inMap.get(number);
                totalMap.put(number, totalMap.getOrDefault(number, 0)+diff);
                inMap.remove(number);
            }
        }

        int standardTime = fees[0];
        int standardFee = fees[1];
        int perMinute = fees[2];
        int perFee = fees[3];

        // 모든 차량 번호 정렬
        Set<String> carSet = new HashSet<>(totalMap.keySet());
        carSet.addAll(inMap.keySet());
        List<String> cars = new ArrayList<>(carSet);
        Collections.sort(cars);

        // 차량별 계산
        List<Integer> result = new ArrayList<>();
        for (String car : cars){
            int totalTime = totalMap.getOrDefault(car,0);
            
            // 출차 기록 없는것 정산
            if(inMap.containsKey(car)){
                totalTime += 1439 - inMap.get(car);
            }

            // 최종 금액 계산
            int totalFee = standardFee;
            if(totalTime > standardTime){
                int over = totalTime - standardTime; 
                int additionalFee = over / perMinute;
                if (over % perMinute > 0) {
                    additionalFee += 1;
                }
                totalFee += additionalFee * perFee;
            }
            result.add(totalFee);
        }

        int[] answer = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            answer[i] = result.get(i);
        }
        return answer;

    }
}