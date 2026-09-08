import java.util.*;

class Solution {
    
    int minCnt = 100;
    int[] spreadWeak;
    int weakLength;
    
    public void dfs(int depth, boolean[] visited, int[] dist, int[] friendSeq) {
        if(depth == dist.length) {
            check(friendSeq);
            return;
        }
        
        for(int i=0; i<dist.length; i++) {
            if(!visited[i]) {
                visited[i] = true;
                friendSeq[depth] = dist[i];
                dfs(depth+1, visited, dist, friendSeq);
                visited[i] = false;
            }
        }
    }
    
    public void check(int[] friendSeq) {
        for(int start=0; start<weakLength; start++) {
            int friendIdx = 0;
            int position = spreadWeak[start] + friendSeq[friendIdx];
            
            for(int j=start; j<start+weakLength; j++) {
                if(position < spreadWeak[j]) {
                    friendIdx++;
                    
                    if(friendIdx==friendSeq.length) break;
                    
                    position = spreadWeak[j] + friendSeq[friendIdx];
                }
            }
            
            minCnt = Math.min(minCnt, friendIdx+1);
        }
    }
    
    public int solution(int n, int[] weak, int[] dist) {
        spreadWeak = new int[weak.length*2];
        
        for(int i=0; i<spreadWeak.length; i++) {
            if(i<weak.length) {
                spreadWeak[i] = weak[i];
            } else {
                spreadWeak[i] = weak[i-weak.length] + n;
            }
        }
        
        weakLength = weak.length;
        boolean[] visited = new boolean[dist.length];
        int[] friendSeq = new int[dist.length];
        
        dfs(0, visited, dist, friendSeq);
        
        return minCnt>dist.length ? -1 : minCnt;
    }
}