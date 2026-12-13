import java.io.*;
import java.util.*;

public class Main {
	
	static class M {
		int x;
		int y;
		int cnt;
		int k;

		public M(int x, int y, int cnt, int k) {
			this.x = x;
			this.y = y;
			this.cnt = cnt;
			this.k = k;
		}
	}
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int K = Integer.parseInt(br.readLine());
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int W = Integer.parseInt(st.nextToken());
		int H = Integer.parseInt(st.nextToken());
		
		int[][] chess = new int[H][W];
		int[][] visited = new int[H][W];
		
		for(int i=0; i<H; i++) {
			Arrays.fill(visited[i],-1);
		}
		
		for(int i=0; i<H; i++) {
			st = new StringTokenizer(br.readLine());
			for(int j=0; j<W; j++) {
				chess[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		
		Deque<M> queue = new ArrayDeque<>();
		
		int[] di = {-1,1,0,0,-2,-2,-1,-1,1,1,2,2};
		int[] dj = {0,0,-1,1,1,-1,2,-2,2,-2,1,-1};
		
		queue.add(new M(0,0,0,K));
		visited[0][0] = K;
		
		int dist = -1;
		
		while(!queue.isEmpty()) {
			M cur = queue.poll();
			
			if(cur.x==H-1 && cur.y==W-1) {
				dist = cur.cnt;
				break;
			}
			
			int moveable = cur.k > 0 ? 12 : 4;
			
			for(int t=0; t<moveable; t++) {
				int ni = cur.x + di[t];
				int nj = cur.y + dj[t];
				
				if(ni<0 || ni>=H || nj<0 || nj>=W) continue;
				
				if(chess[ni][nj] == 1) continue;
				
				int remainK = t>3 ? cur.k-1 : cur.k;
				
				if(remainK > visited[ni][nj]) {
					visited[ni][nj] = remainK;
					queue.add(new M(ni,nj,cur.cnt+1,remainK));
				}
			}
		}
		
		System.out.print(dist);
	}
}
