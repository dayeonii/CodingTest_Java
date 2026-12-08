import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
	static boolean swapped, transposed;

	static long result = Long.MAX_VALUE; // 거리 제곱이 정답이므로 int 범위를 넘음
	static int ansMx, ansMy, ansKx, ansKy; // 정답 출력용 선택한 우체국 좌표

	static int mx, my, kx, ky, a, b, m, k;
	static Point[] mat, kor;

	static class Point {
		int x, y;

		Point(int x, int y) {
			this.x = x;
			this.y = y;
		}
	}

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st = new StringTokenizer(br.readLine());

		// init
		swapped = false;
		transposed = false;

		// read input
		mx = Integer.parseInt(st.nextToken());
		my = Integer.parseInt(st.nextToken());
		a = Integer.parseInt(st.nextToken());

		st = new StringTokenizer(br.readLine());
		kx = Integer.parseInt(st.nextToken());
		ky = Integer.parseInt(st.nextToken());
		b = Integer.parseInt(st.nextToken());

		st = new StringTokenizer(br.readLine());
		m = Integer.parseInt(st.nextToken());
		k = Integer.parseInt(st.nextToken());

		mat = new Point[m];
		for (int i = 0; i < m; i++) {
			st = new StringTokenizer(br.readLine());
			int x = Integer.parseInt(st.nextToken());
			int y = Integer.parseInt(st.nextToken());
			mat[i] = new Point(x, y);
		}

		kor = new Point[k];
		for (int i = 0; i < k; i++) {
			st = new StringTokenizer(br.readLine());
			int x = Integer.parseInt(st.nextToken());
			int y = Integer.parseInt(st.nextToken());
			kor[i] = new Point(x, y);
		}

		// solve
		// 1. find position and normalize
		normalize();

		// 2. select each post office
		int[] matRow = selectPost(mat, my, a, true);
		int[] korRow = selectPost(kor, ky, b, false);

		// 3. search best comb
		search(matRow, korRow);

		// 4. restore
		restore();

		// print output
		sb.append(result).append('\n').append(ansMx).append(' ').append(ansMy).append('\n').append(ansKx).append(' ')
				.append(ansKy);

		System.out.print(sb);
	}

	private static void restore() {

		int temp;

		// 둘 다 되어있으면 swapped 먼저 해야된다
		if (swapped) {
			temp = ansMx;
			ansMx = ansKx;
			ansKx = temp;
			temp = ansMy;
			ansMy = ansKy;
			ansKy = temp;
		}

		if (transposed) {
			temp = ansMx;
			ansMx = ansMy;
			ansMy = temp;
			temp = ansKx;
			ansKx = ansKy;
			ansKy = temp;
		}

	}

	private static void search(int[] matRow, int[] korRow) {
		// 완탐으로 최소 비용 찾기
		for (int i = 0; i < matRow.length; i++) {
			if (matRow[i] == Integer.MIN_VALUE)
				continue; // 빈 줄
			int y1 = my + i; // 다시 실제 좌표로 계산

			for (int j = 0; j < korRow.length; j++) {
				if (korRow[j] == Integer.MAX_VALUE)
					continue;
				int y2 = ky + j;

				long dx = korRow[j] - matRow[i];
				long dy = y2 - y1;
				long dist = dx * dx + dy * dy;

				if (dist < result) {
					result = dist;
					ansMx = matRow[i];
					ansMy = y1;
					ansKx = korRow[j];
					ansKy = y2;
				}
			}
		}

	}

	private static int[] selectPost(Point[] points, int baseY, int size, boolean type) {

		int[] row = new int[size + 1];

		// type == true 맨 오른쪽 우체국 찾기, false 맨 왼쪽 우체국 찾기
		Arrays.fill(row, type ? Integer.MIN_VALUE : Integer.MAX_VALUE);

		for (Point p : points) {
			int i = p.y - baseY; // 해당 마을에서 몇번째 줄인지 인덱스
			row[i] = type ? Math.max(row[i], p.x) : Math.min(row[i], p.x);
		}
		return row;
	}

	private static void normalize() {
		// 좌우로 판단할지 상하로 판단할지
		boolean horizontal = (mx + a < kx) || (kx + b < mx);

		// 위아래로 떨어져 있는 경우 -> 좌표 전치
		if (!horizontal) {
			transpose();
			transposed = true;
		}
		// 좌우로 떨어져있는 경우에서, Mat이 오른쪽이면 -> swap
		if (kx + b < mx) {
			swapRole();
			swapped = true;
		}
	}

	// Mat와 Kor의 역할 바꾸기
	private static void swapRole() {
		int temp;
		temp = mx;
		mx = kx;
		kx = temp;
		temp = my;
		my = ky;
		ky = temp;
		temp = a;
		a = b;
		b = temp;
		temp = m;
		m = k;
		k = temp;

		Point[] temP = mat;
		mat = kor;
		kor = temP;

	}

	// 각 마을의 x와 y 좌표 전치
	private static void transpose() {
		int temp;
		temp = mx;
		mx = my;
		my = temp;
		temp = kx;
		kx = ky;
		ky = temp;
		for (Point p : mat) {
			temp = p.x;
			p.x = p.y;
			p.y = temp;
		}
		for (Point p : kor) {
			temp = p.x;
			p.x = p.y;
			p.y = temp;
		}
	}
}
