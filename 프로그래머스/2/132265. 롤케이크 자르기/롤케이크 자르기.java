import java.util.*;

class Solution {
    public int solution(int[] topping) {
        Map<Integer,Integer> toppingCountMap = new HashMap<>();
        
        for(int n : topping) {
            toppingCountMap.put(n,toppingCountMap.getOrDefault(n,0)+1);
        }
        
        Map<Integer,Integer> divMap = new HashMap<>();
        int answer = 0;
        
        for(int k : topping) {
            int afterDiv = toppingCountMap.get(k)-1;
            if(afterDiv==0) {
                toppingCountMap.remove(k);
            } else {
                toppingCountMap.put(k,toppingCountMap.get(k)-1);
            }
            
            divMap.put(k,divMap.getOrDefault(k,0)+1);
            
            if(divMap.size()==toppingCountMap.size()) {
                answer++;
            }
        }
        
        return answer;
    }
}