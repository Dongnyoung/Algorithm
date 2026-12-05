import java.util.*;
class Solution {
    public String[] solution(String[] record) {
        Map<String,String> map = new HashMap<>();
        List<String> list = new ArrayList<>();
        for(String r: record){
            String[] cmd = r.split(" ");
            
            
            String command = cmd[0];
            String id = cmd[1];
            
            if(command.equals("Enter")){
                map.put(id,cmd[2]);
                list.add("Enter,"+id); // ","로 나누고 id로 map에서 찾고 ~~님이 들어왔습니다로 매핑
                
            }
            else if(command.equals("Change")){
                map.put(id,cmd[2]);
            }
            else{
                list.add("Leave,"+id); 
            }
            
        }
        String[] answer = new String[list.size()];
        for(int i=0;i<list.size();i++){
            String cmd = list.get(i);
            String[] line = cmd.split(",");
            if(line[0].equals("Enter")){
                answer[i] = map.get(line[1])+"님이 들어왔습니다.";
            }
            else{
                answer[i] = map.get(line[1])+"님이 나갔습니다.";
            }
        }
        return answer;
    }
}