import java.util.*;

class Solution {
    
    public int gcd(int a, int b) {
        while (b != 0) {
            int r = a % b; // 나머지 구하기
            a = b;         // B를 새로운 A로
            b = r;         // 나머지를 새로운 B로
        }
        
        return a;
    }
    
    public long solution(int w, int h) {
        int g = gcd(w,h);
        
        int notUseBox = (w/g) + (h/g) - 1;
        
        long answer = (long) w * h - (g * notUseBox);
        
        return answer;
    }
}