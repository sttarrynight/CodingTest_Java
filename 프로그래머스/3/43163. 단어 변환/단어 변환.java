import java.util.*;

class Solution {
    
    static int answer;
    static boolean[] visited;
    
    public void dfs(int depth, String now, String tar, String[] words) {
        if(now.equals(tar)) {
            answer = Math.min(answer, depth);
            return;
        }
        
        for(int i=0; i<words.length; i++) {
            if(!visited[i] && canConvert(now, words[i])) {
                visited[i] = true;
                dfs(depth+1, words[i], tar, words);
                visited[i] = false;
            }
        }
    }
    
    public boolean canConvert(String s1, String s2) {
        int diffCnt = 0;
        for(int i=0; i<s1.length(); i++) {
            if(diffCnt > 1) return false;
            if(s1.charAt(i) != s2.charAt(i)) diffCnt++;
        }
        
        return diffCnt==1 ? true : false;
    }
    
    public int solution(String begin, String target, String[] words) {
        Set<String> wordsSet = new HashSet<>();
        
        for(String s : words) {
            wordsSet.add(s);
        }
        
        if(!wordsSet.contains(target)) return 0;
        
        answer = Integer.MAX_VALUE;
        visited = new boolean[words.length];
        
        dfs(0, begin, target, words);
        
        return answer;
    }
}