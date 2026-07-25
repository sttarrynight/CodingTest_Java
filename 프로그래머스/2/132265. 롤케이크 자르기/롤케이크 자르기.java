import java.util.*;

class Solution {
    public int solution(int[] topping) {
        int[] left = new int[10001];
        int[] right = new int[10001];
        
        int leftCnt = 0;
        int rightCnt = 0;
        
        for(int n : topping) {
            if(right[n]==0) rightCnt++;
            right[n]++;
        }
        
        int answer = 0;
        
        for(int k : topping) {
            right[k]--;
            if(right[k]==0) rightCnt--;
            
            if(left[k]==0) leftCnt++;
            left[k]++;
            
            if(rightCnt==leftCnt) answer++;
        }
        
        return answer;
    }
}