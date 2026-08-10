import java.util.*;

class Solution {
    public int solution(int[] queue1, int[] queue2) {
        int[] totalArray = new int[queue1.length + queue2.length];
        
        int i = 0;
        long sum1 = 0;
        long sum2 = 0;
        
        for(int q1 : queue1) {
            totalArray[i++] = q1;
            sum1 += q1;
        }
        
        for(int q2 : queue2) {
            totalArray[i++] = q2;
            sum2 += q2;
        }
        
        
        
        long targetSum = (sum1 + sum2) / 2;
        int limit = queue1.length * 4;
        
        int start = 0;
        int end = queue1.length;
        int count = 0;
        
        while(count <= limit) {
            if(sum1 == targetSum) {
                return count;
            }
            
            if(sum1 < targetSum) {
                if(end >= totalArray.length) {
                    end %= totalArray.length;
                }
                sum1 += totalArray[end];
                sum2 -= totalArray[end];
                end++;
            }
            
            else if(sum1 > targetSum) {
                if(start >= totalArray.length) {
                    start %= totalArray.length;
                }
                sum1 -= totalArray[start];
                sum2 += totalArray[start];
                start++;
            }
            
            count++;
        }
        
        if(count > limit) return -1;
        
        return count;
    }
}