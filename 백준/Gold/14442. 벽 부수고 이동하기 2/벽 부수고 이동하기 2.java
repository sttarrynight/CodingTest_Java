import java.util.*;
import java.io.*;

public class Main {
	
	static class Horse {
		int x, y, cnt, left;
		
		public Horse(int x, int y, int cnt, int left) {
			this.x = x;
			this.y = y;
			this.cnt = cnt;
			this.left = left;
		}
	}

	public static void main(String[] args) throws IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());
		
		int[][] map = new int[N][M];
		
		for(int i=0; i<N; i++) {
			String str = br.readLine();
			for(int j=0; j<M; j++) {
				map[i][j] = str.charAt(j) - '0';
			}
		}
		
		int[][] visited = new int[N][M];
		
		for(int i=0; i<N; i++) {
			Arrays.fill(visited[i],-1);
		}
		
		Deque<Horse> queue = new ArrayDeque<>();
		
		queue.add(new Horse(0,0,1,K));
		visited[0][0] = K;
		
		int[] di = {-1,1,0,0};
		int[] dj = {0,0,-1,1};
		
		int dist = -1;
		
		while(!queue.isEmpty()) {
			Horse cur = queue.poll();
			
			if(cur.x == N-1 && cur.y == M-1) {
				dist = cur.cnt;
				break;
			}
			
			for(int t=0; t<4; t++) {
				int ni = cur.x + di[t];
				int nj = cur.y + dj[t];
				
				if(ni<0 || ni>=N || nj<0 || nj>=M) continue;
				
				int remainK = map[ni][nj]==1 ? cur.left - 1 : cur.left;
				
				if(remainK < 0) continue;
				
				if(remainK > visited[ni][nj]) {
					visited[ni][nj] = remainK;
					queue.add(new Horse(ni,nj,cur.cnt+1,remainK));
				}
			}
		}
		
		System.out.print(dist);
	}

}
