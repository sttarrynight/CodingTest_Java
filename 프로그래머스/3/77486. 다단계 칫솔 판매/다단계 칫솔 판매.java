import java.util.*;

class Solution {
    public int[] solution(String[] enroll, String[] referral, String[] seller, int[] amount) {
        Map<String,String> referralMap = new HashMap<>();
        Map<String,Integer> totalGetMap = new HashMap<>();
        
        for(int i=0; i<enroll.length; i++) {
            referralMap.put(enroll[i],referral[i]);
            totalGetMap.put(enroll[i],0);
        }
        
        for(int i=0; i<seller.length; i++) {
            String sellee = seller[i];
            int amt = amount[i] * 100;
            
            while(true) {
                if(amt < 10) {
                    totalGetMap.put(sellee,totalGetMap.get(sellee) + amt);
                    break;
                }
                
                int tenPer = (int) (amt * 0.10);
                
                totalGetMap.put(sellee,totalGetMap.get(sellee) + (amt - tenPer));
                
                amt = tenPer;
                sellee = referralMap.get(sellee);
                
                if(sellee.equals("-")) {
                    break;
                }
            }
        }
        
        int[] answer = new int[enroll.length];
        
        for(int i=0; i<answer.length; i++) {
            answer[i] = totalGetMap.get(enroll[i]);
        }
        
        return answer;
    }
}