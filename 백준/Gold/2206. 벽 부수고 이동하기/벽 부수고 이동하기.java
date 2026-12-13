import java.io.*;
import java.util.*;

public class Main {
	
	static class P {
		int x, y, cnt, k;
		
		public P(int x, int y, int cnt, int k) {
			this.x = x;
			this.y = y;
			this.cnt = cnt;
			this.k = k;
		}
	}
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		
		int[][] map = new int[N][M];
		
		for(int i=0; i<N; i++) {
			String str = br.readLine();
			for(int j=0; j<M; j++) {
				map[i][j] = str.charAt(j) - '0';
			}
		}
		
		Deque<P> queue = new ArrayDeque<>();
		int[][] visited = new int[N][M];
		
		for(int i=0; i<N; i++) {
			Arrays.fill(visited[i],-1);
		}
		
		queue.add(new P(0,0,1,1));
		visited[0][0] = 1;
		
		int[] di = {-1,1,0,0};
		int[] dj = {0,0,-1,1};
		
		int dist = -1;
		
		while(!queue.isEmpty()) {
			P cur = queue.poll();
			
			if(cur.x==N-1 && cur.y==M-1) {
				dist = cur.cnt;
				break;
			}
			
			for(int x=0; x<4; x++) {
				int ni = cur.x + di[x];
				int nj = cur.y + dj[x];
				
				if(ni<0 || ni>=N || nj<0 || nj>=M) continue;
				
				if(map[ni][nj] == 1) {
					if(cur.k > 0 && cur.k-1 > visited[ni][nj]) {
						visited[ni][nj] = 0;
						queue.add(new P(ni,nj,cur.cnt+1,cur.k-1));
					} else continue;
				} else {
					if(cur.k > visited[ni][nj]) {
						visited[ni][nj] = cur.k;
						queue.add(new P(ni,nj,cur.cnt+1,cur.k));
					}
				}
			}
		}
		
		System.out.print(dist);
	}
}
