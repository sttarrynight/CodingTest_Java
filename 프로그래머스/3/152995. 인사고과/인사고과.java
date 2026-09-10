import java.util.*;

class Solution {
    public int solution(int[][] scores) {
        int[] wanho = scores[0];
        
        Arrays.sort(scores, (s1,s2) -> {
            if(s1[0] != s2[0]) {
                return s2[0] - s1[0];
            } else {
                return s1[1] - s2[1];
            }
        });
        
        int rank = 1;
        int max = -1;
        int wanhoSum = wanho[0] + wanho[1];
        
        for(int i=0; i<scores.length; i++) {
            if(scores[i][1] < max) {
                if(scores[i][0]==wanho[0] && scores[i][1]==wanho[1]) return -1;
                continue;
            }
            
            if(scores[i][0] + scores[i][1] > wanhoSum) {
                rank++;
            }
            
            if(scores[i][1] > max) {
                max = scores[i][1];
            }
        }
        
        return rank;
    }
}