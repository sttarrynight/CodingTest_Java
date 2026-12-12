import java.io.*;
import java.util.*;

public class Main {
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int[] budgets = new int[N];
		
		int left = 1;
		int right = 0;
		
		for(int i=0; i<N; i++) {
			budgets[i] = Integer.parseInt(st.nextToken());
			right = Math.max(right,budgets[i]);
		}
		
		int TotalBudget = Integer.parseInt(br.readLine());
		
		while(left < right) {
			int mid = (left + right + 1) / 2;
			int sum = 0;
			
			for(int i=0; i<budgets.length; i++) {
				sum += budgets[i] <= mid ? budgets[i] : mid;
				if(sum > TotalBudget) break;
			}
			
			if(sum > TotalBudget) {
				right = mid - 1;
			} else {
				left = mid;
			}
		}
		
		System.out.print(left);
	}
}