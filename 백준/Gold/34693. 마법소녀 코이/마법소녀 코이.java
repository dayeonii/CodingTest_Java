import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int T = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= T; tc++) {
			int k = Integer.parseInt(br.readLine());
			boolean isOdd = (k % 2) != 0;

			int a = 0, b = 0, c = 0;

			if (isOdd) {
				int n = (k+3)/2;
				a = n+1;
				b = n;
				c = 2;
			} else {
				int n = k/2;
				a = n+1;
				b = n;
				c = 1;
			}

			sb.append(a).append(" - ").append(b).append(" - ").append(c).append('\n');
		}
		System.out.print(sb);
	}
}
