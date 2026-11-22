import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int longCnt = N / 4;
        StringBuilder sb = new StringBuilder();
        while(longCnt-- > 0) {
            sb.append("long ");
        }
        System.out.print(sb.append("int"));
    }
}