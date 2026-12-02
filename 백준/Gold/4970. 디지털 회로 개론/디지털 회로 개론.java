import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

	static int result;
	static char[] s;
	static int idx;
	static int p, q, r;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		while (true) {
			String line = br.readLine();
			// 테스트케이스 종료
			if (line.equals(".")) {
				break;
			}

			// init
			result = 0;
			s = line.toCharArray();

			// p, q, r에 대해서 27가지 완전 탐색
			for (p = 0; p < 3; p++) {
				for (q = 0; q < 3; q++) {
					for (r = 0; r < 3; r++) {
						idx = 0; // 이번 (p,q,r)쌍에 대해서 식을 처음부터 읽기
						if (calculate() == 2) {
							result++;
						}
					}
				}
			}

			// 출력
			sb.append(result).append('\n');
		}
		System.out.print(sb);
	}

	private static int calculate() {
		// 현재 보고있는 문자
		char c = s[idx++];

		// 만약 숫자가 들어오면 숫자 그대로 반환
		if (c >= '0' && c <= '2') {
			return c - '0';
		}

		// 만약 p,q,r이 들어오면 문자 그대로 반환
		if (c == 'P')
			return p;
		if (c == 'Q')
			return q;
		if (c == 'R')
			return r;

		// NOT이 들어오면 다음 문자를 반전해서 리턴
		if (c == '-')
			return 2 - calculate();

		// 괄호가 입력되면 AND, OR 처리
		// 이항연산자 (x op y) 형태
		// if (c == '(')
			int x = calculate();
			char op = s[idx++];
			int y = calculate();

			// 닫는 괄호는 볼 필요 없으니까 그냥 건너뜀
			idx++;

			// 연산자가 무엇이냐에 따라 처리하기
			// AND : min(x, y)
			// OR : max(x, y)
			return op == '*' ? Math.min(x, y) : Math.max(x, y);
		
	}
}
