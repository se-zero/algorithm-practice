import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public String[] solution(String[] record) {
        Map<String, String> uid = new HashMap<>();
        List<String> message = new ArrayList<>();
        
        // uid로 결과 만들기
        for (String s : record){
            String[] informs = s.split(" ");
            String status = informs[0];
            String id = informs[1];


            if (status.equals("Leave")) {
                message.add(id + " 님이" + " 나갔습니다.");
            } else {
                String name = informs[2];

                if(status.equals("Enter")){
                    uid.put(id,name);
                    message.add(id + " 님이"+ " 들어왔습니다.");
                } else if (status.equals("Change")) {
                    uid.put(id,name);
                }
            }


        }

        // uid 치환
        String[] answer = new String[message.size()];
        for (int i = 0; i < message.size(); i++) {
            String[] tmp = message.get(i).split(" ");
            tmp[0] = uid.get(tmp[0]);

            String result = tmp[0]+tmp[1]+" "+tmp[2];
            answer[i] = result;
        }
        return answer;
    }
}