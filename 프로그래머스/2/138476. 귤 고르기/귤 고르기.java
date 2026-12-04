import java.util.*;
class Solution {
    
    public int solution(int k, int[] tangerine) {
        int answer = 0;
        Map<Integer,Integer> map = new HashMap<>();
        
        PriorityQueue<Integer> pq = new PriorityQueue<>((o1,o2)->{
           return Integer.compare(o2,o1); 
        });
        for(int t : tangerine){
            map.put(t,map.getOrDefault(t,0)+1);
        }
        
        for(Map.Entry<Integer,Integer> m: map.entrySet()){
            pq.add(m.getValue());
        }
        while(k>0){
            k-= pq.poll();
            answer++;
          
        }
        return answer;
    }
}